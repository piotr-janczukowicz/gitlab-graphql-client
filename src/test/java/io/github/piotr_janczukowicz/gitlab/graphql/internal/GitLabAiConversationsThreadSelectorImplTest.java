package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiConversationsThreadsConversationType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiConversationsThreadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"conversationType\":\"DUO_CHAT_LEGACY\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"lastUpdatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiConversationsThreadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.conversationType());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.lastUpdatedAt());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiConversationsThreadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiConversationsThreadSelectorImpl::new,
                GitLabAiConversationsThreadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiConversationsThreadsConversationType.DUO_CHAT_LEGACY,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
