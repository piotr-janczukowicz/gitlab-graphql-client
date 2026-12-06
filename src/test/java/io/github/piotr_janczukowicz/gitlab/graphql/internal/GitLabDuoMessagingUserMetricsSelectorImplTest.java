package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoMessagingUserMetricsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"aiDuoMessagingFeedbackSubmittedEventCount\":1" + "," + "\"lastDuoActivityOn\":\"2024-05-01\"" + ","
                    + "\"totalEventCount\":1" + "," + "\"triggerSlackDuoEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDuoMessagingUserMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiDuoMessagingFeedbackSubmittedEventCount());
        values.add(selector.lastDuoActivityOn());
        values.add(selector.totalEventCount());
        values.add(selector.triggerSlackDuoEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoMessagingUserMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoMessagingUserMetricsSelectorImpl::new,
                GitLabDuoMessagingUserMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, LocalDate.of(2024, 5, 1), 1, 1);
    }
}
