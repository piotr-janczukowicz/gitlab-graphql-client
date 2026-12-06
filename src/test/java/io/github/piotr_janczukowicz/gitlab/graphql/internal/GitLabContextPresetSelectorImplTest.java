package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiChatQuestionCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContextPresetSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aiResourceData\":\"x\"" + ","
            + "\"questionCategories\":[{\"contextual\": true}]" + "," + "\"questions\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabContextPresetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiResourceData());
        values.add(selector.questionCategories(GitLabAiChatQuestionCategorySelector::contextual));
        values.add(selector.questions());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContextPresetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabContextPresetSelectorImpl::new, GitLabContextPresetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(true), List.of("x"));
    }
}
