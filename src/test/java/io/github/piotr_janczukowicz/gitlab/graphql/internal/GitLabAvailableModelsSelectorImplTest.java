package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelSelectionOfferedModelSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAvailableModelsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"defaultModel\":{\"costIndicator\": \"x\"}" + "," + "\"pinnedModel\":{\"costIndicator\": \"x\"}"
                    + "," + "\"selectableModels\":[{\"costIndicator\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabAvailableModelsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.defaultModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.pinnedModel(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        values.add(selector.selectableModels(GitLabAiModelSelectionOfferedModelSelector::costIndicator));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAvailableModelsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAvailableModelsSelectorImpl::new,
                GitLabAvailableModelsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"));
    }
}
