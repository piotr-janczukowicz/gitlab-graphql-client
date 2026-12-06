package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStatus;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiConfigSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"errors\":[\"x\"]" + "," + "\"includes\":[{\"blob\": \"x\"}]" + "," + "\"mergedYaml\":\"x\"" + ","
                    + "\"stages\":{\"nodes\": [{\"name\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"status\":\"VALID\"" + "," + "\"warnings\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.errors());
        values.add(selector.includes(GitLabCiConfigIncludeSelector::blob));
        values.add(selector.mergedYaml());
        values.add(selector.stages(Paging.first(1), GitLabCiConfigStageSelector::name));
        values.add(selector.status());
        values.add(selector.warnings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiConfigSelectorImpl::new, GitLabCiConfigSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        List.of("x"),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        GitLabCiConfigStatus.VALID,
                        List.of("x"));
    }
}
