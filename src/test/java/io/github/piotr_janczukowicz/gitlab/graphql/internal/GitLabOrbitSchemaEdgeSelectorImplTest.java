package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaNodeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitSchemaEdgeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + ","
            + "\"endpoints\":{\"nodes\": [{\"source\": {\"description\": \"x\"}}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitSchemaEdgeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(
                selector.endpoints(Paging.first(1), child -> child.source(GitLabOrbitSchemaNodeSelector::description)));
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitSchemaEdgeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitSchemaEdgeSelectorImpl::new,
                GitLabOrbitSchemaEdgeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", new Connection<>(List.of("x"), false, null), "x");
    }
}
