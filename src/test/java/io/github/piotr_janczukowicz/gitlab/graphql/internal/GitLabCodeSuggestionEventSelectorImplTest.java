package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSuggestionEventSelectorImplTest {

    private static final String RESPONSE = "{" + "\"event\":\"CODE_SUGGESTIONS_REQUESTED\"" + "," + "\"language\":\"x\""
            + "," + "\"suggestionSize\":\"x\"" + "," + "\"timestamp\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"uniqueTrackingId\":\"x\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabCodeSuggestionEventSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.event());
        values.add(selector.language());
        values.add(selector.suggestionSize());
        values.add(selector.timestamp());
        values.add(selector.uniqueTrackingId());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodeSuggestionEventSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodeSuggestionEventSelectorImpl::new,
                GitLabCodeSuggestionEventSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED,
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        true);
    }
}
