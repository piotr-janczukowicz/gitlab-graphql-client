package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiInstanceUsageEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"event\":\"CODE_SUGGESTIONS_REQUESTED\"" + ","
            + "\"extras\":\"text\"" + "," + "\"namespacePath\":\"x\"" + "," + "\"timestamp\":\"2024-05-01T10:15:30Z\""
            + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabAiInstanceUsageEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.event());
        values.add(selector.extras());
        values.add(selector.namespacePath());
        values.add(selector.timestamp());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiInstanceUsageEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiInstanceUsageEventSelectorImpl::new,
                GitLabAiInstanceUsageEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED,
                        GitLabJson.of("text"),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true);
    }
}
