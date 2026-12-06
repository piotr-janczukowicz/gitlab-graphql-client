package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDefinitionStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdDefinitionStepSelectorImplTest {

    private static final String RESPONSE = "{" + "\"environment\":{\"applicationsCount\": 1}" + "," + "\"name\":\"x\""
            + "," + "\"params\":\"text\"" + "," + "\"parentPath\":\"x\"" + "," + "\"path\":\"x\"" + ","
            + "\"stepType\":\"x\"" + "," + "\"steps\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabCdDefinitionStepSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.environment(GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.name());
        values.add(selector.params());
        values.add(selector.parentPath());
        values.add(selector.path());
        values.add(selector.stepType());
        values.add(selector.steps(GitLabCdDefinitionStepSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdDefinitionStepSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdDefinitionStepSelectorImpl::new,
                GitLabCdDefinitionStepSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", GitLabJson.of("text"), "x", "x", "x", List.of("x"));
    }
}
