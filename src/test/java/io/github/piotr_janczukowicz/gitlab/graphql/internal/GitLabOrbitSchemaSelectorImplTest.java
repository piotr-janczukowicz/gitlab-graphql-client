package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaEdgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaNodeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitSchemaSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"edges\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"nodes\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabOrbitSchemaSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.edges(Paging.first(1), GitLabOrbitSchemaEdgeSelector::description));
        values.add(selector.nodes(Paging.first(1), GitLabOrbitSchemaNodeSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitSchemaSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabOrbitSchemaSelectorImpl::new, GitLabOrbitSchemaSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null), new Connection<>(List.of("x"), false, null));
    }
}
