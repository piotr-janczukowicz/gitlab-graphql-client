package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStageV2Selector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigV2SelectorImplTest {

    private static final String RESPONSE = "{" + "\"errors\":[\"x\"]" + "," + "\"includes\":[{\"blob\": \"x\"}]" + ","
            + "\"mergedYaml\":\"x\"" + "," + "\"stages\":[{\"name\": \"x\"}]" + "," + "\"status\":\"VALID\"" + ","
            + "\"warnings\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigV2SelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.errors());
        values.add(selector.includes(GitLabCiConfigIncludeSelector::blob));
        values.add(selector.mergedYaml());
        values.add(selector.stages(GitLabCiConfigStageV2Selector::name));
        values.add(selector.status());
        values.add(selector.warnings());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigV2SelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiConfigV2SelectorImpl::new, GitLabCiConfigV2SelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"), List.of("x"), "x", List.of("x"), GitLabCiConfigStatus.VALID, List.of("x"));
    }
}
