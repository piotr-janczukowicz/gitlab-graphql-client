package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaDisplaySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaDomainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaPropertySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitSchemaNodeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"display\":{\"color\": \"x\"}" + ","
            + "\"domain\":{\"name\": \"x\"}" + "," + "\"labelProperty\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"primaryKey\":\"x\"" + ","
            + "\"properties\":{\"nodes\": [{\"dataType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabOrbitSchemaNodeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.display(GitLabOrbitSchemaDisplaySelector::color));
        values.add(selector.domain(GitLabOrbitSchemaDomainSelector::name));
        values.add(selector.labelProperty());
        values.add(selector.name());
        values.add(selector.primaryKey());
        values.add(selector.properties(Paging.first(1), GitLabOrbitSchemaPropertySelector::dataType));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitSchemaNodeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitSchemaNodeSelectorImpl::new,
                GitLabOrbitSchemaNodeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", new Connection<>(List.of("x"), false, null));
    }
}
