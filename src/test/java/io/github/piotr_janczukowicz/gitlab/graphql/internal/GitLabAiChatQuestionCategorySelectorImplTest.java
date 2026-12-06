package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiChatQuestionCategorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"contextual\":true" + "," + "\"key\":\"x\"" + ","
            + "\"questions\":[\"x\"]" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiChatQuestionCategorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contextual());
        values.add(selector.key());
        values.add(selector.questions());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiChatQuestionCategorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiChatQuestionCategorySelectorImpl::new,
                GitLabAiChatQuestionCategorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", List.of("x"), "x");
    }
}
