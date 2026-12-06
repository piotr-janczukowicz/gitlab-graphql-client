package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageExtrasSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiMessageType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiMessageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"chunkId\":1" + "," + "\"content\":\"x\"" + ","
            + "\"contentHtml\":\"x\"" + "," + "\"errors\":[\"x\"]" + "," + "\"extras\":{\"hasFeedback\": true}" + ","
            + "\"id\":\"x\"" + "," + "\"requestId\":\"x\"" + "," + "\"role\":\"USER\"" + "," + "\"threadId\":\"x\""
            + "," + "\"timestamp\":\"2024-05-01T10:15:30Z\"" + "," + "\"type\":\"TOOL\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiMessageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.chunkId());
        values.add(selector.content());
        values.add(selector.contentHtml());
        values.add(selector.errors());
        values.add(selector.extras(GitLabAiMessageExtrasSelector::hasFeedback));
        values.add(selector.id());
        values.add(selector.requestId());
        values.add(selector.role());
        values.add(selector.threadId());
        values.add(selector.timestamp());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiMessageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiMessageSelectorImpl::new, GitLabAiMessageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        "x",
                        "x",
                        List.of("x"),
                        true,
                        "x",
                        "x",
                        GitLabAiMessageRole.USER,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabAiMessageType.TOOL);
    }
}
