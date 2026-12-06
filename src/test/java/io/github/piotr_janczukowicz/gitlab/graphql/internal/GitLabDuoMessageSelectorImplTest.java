package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageKind;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoMessageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"additionalContext\":[{\"category\": \"FILE\"}]" + ","
            + "\"alternativeCount\":1" + "," + "\"componentName\":\"x\"" + "," + "\"content\":\"x\"" + ","
            + "\"correlationId\":\"x\"" + "," + "\"kind\":\"PROMPT\"" + "," + "\"messageId\":\"x\"" + ","
            + "\"messageSubType\":\"x\"" + "," + "\"messageType\":\"x\"" + "," + "\"parentTs\":\"x\"" + ","
            + "\"role\":\"x\"" + "," + "\"status\":\"x\"" + "," + "\"subsessionId\":\"x\"" + "," + "\"threadTs\":\"x\""
            + "," + "\"timestamp\":\"x\"" + "," + "\"toolInfo\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDuoMessageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.additionalContext(GitLabAiAdditionalContextSelector::category));
        values.add(selector.alternativeCount());
        values.add(selector.componentName());
        values.add(selector.content());
        values.add(selector.correlationId());
        values.add(selector.kind());
        values.add(selector.messageId());
        values.add(selector.messageSubType());
        values.add(selector.messageType());
        values.add(selector.parentTs());
        values.add(selector.role());
        values.add(selector.status());
        values.add(selector.subsessionId());
        values.add(selector.threadTs());
        values.add(selector.timestamp());
        values.add(selector.toolInfo());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoMessageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDuoMessageSelectorImpl::new, GitLabDuoMessageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(GitLabAiAdditionalContextCategory.FILE),
                        1,
                        "x",
                        "x",
                        "x",
                        GitLabDuoMessageKind.PROMPT,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x");
    }
}
