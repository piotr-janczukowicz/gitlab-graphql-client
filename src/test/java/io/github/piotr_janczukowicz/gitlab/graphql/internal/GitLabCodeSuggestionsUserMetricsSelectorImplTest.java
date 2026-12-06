package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSuggestionsUserMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"codeSuggestionAcceptedInIdeEventCount\":1" + ","
            + "\"codeSuggestionDirectAccessTokenRefreshEventCount\":1" + ","
            + "\"codeSuggestionRejectedInIdeEventCount\":1" + "," + "\"codeSuggestionShownInIdeEventCount\":1" + ","
            + "\"codeSuggestionsRequestedEventCount\":1" + "," + "\"lastDuoActivityOn\":\"2024-05-01\"" + ","
            + "\"totalEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCodeSuggestionsUserMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.codeSuggestionAcceptedInIdeEventCount());
        values.add(selector.codeSuggestionDirectAccessTokenRefreshEventCount());
        values.add(selector.codeSuggestionRejectedInIdeEventCount());
        values.add(selector.codeSuggestionShownInIdeEventCount());
        values.add(selector.codeSuggestionsRequestedEventCount());
        values.add(selector.lastDuoActivityOn());
        values.add(selector.totalEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodeSuggestionsUserMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodeSuggestionsUserMetricsSelectorImpl::new,
                GitLabCodeSuggestionsUserMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, LocalDate.of(2024, 5, 1), 1);
    }
}
