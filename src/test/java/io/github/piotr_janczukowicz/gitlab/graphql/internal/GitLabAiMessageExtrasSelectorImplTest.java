package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiMessageExtrasSelectorImplTest {

    private static final String RESPONSE = "{" + "\"additionalContext\":[{\"category\": \"FILE\"}]" + ","
            + "\"hasFeedback\":true" + "," + "\"sources\":[\"text\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAiMessageExtrasSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.additionalContext(GitLabAiAdditionalContextSelector::category));
        values.add(selector.hasFeedback());
        values.add(selector.sources());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiMessageExtrasSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiMessageExtrasSelectorImpl::new,
                GitLabAiMessageExtrasSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(List.of(GitLabAiAdditionalContextCategory.FILE), true, List.of(GitLabJson.of("text")));
    }
}
