package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionAllowListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelSelectionNamespaceFeatureSettingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowList\":{\"enabled\": true}" + ","
            + "\"defaultModel\":{\"costIndicator\": \"x\"}" + "," + "\"feature\":\"x\"" + "," + "\"mainFeature\":\"x\""
            + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"selectableModels\":[{\"costIndicator\": \"x\"}]" + "," + "\"selectedModel\":{\"costIndicator\": \"x\"}"
            + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabAiModelSelectionNamespaceFeatureSettingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowList(GitLabAiModelSelectionAllowListSelector::enabled));
        values.add(selector.defaultModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.feature());
        values.add(selector.mainFeature());
        values.add(selector.namespace(GitLabGroupSelector::achievementsPath));
        values.add(selector.selectableModels(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.selectedModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelSelectionNamespaceFeatureSettingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelSelectionNamespaceFeatureSettingSelectorImpl::new,
                GitLabAiModelSelectionNamespaceFeatureSettingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x", "x", List.of("x"), "x", "x");
    }
}
