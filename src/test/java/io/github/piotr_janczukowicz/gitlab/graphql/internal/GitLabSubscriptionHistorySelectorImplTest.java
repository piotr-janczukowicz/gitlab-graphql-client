package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistoryChangeType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionHistorySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"changeType\":\"GITLAB_SUBSCRIPTION_UPDATED\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
                    + "," + "\"endDate\":\"2024-05-01T10:15:30Z\"" + "," + "\"maxSeatsUsed\":1" + "," + "\"seats\":1"
                    + "," + "\"seatsInUse\":1" + "," + "\"startDate\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionHistorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.changeType());
        values.add(selector.createdAt());
        values.add(selector.endDate());
        values.add(selector.maxSeatsUsed());
        values.add(selector.seats());
        values.add(selector.seatsInUse());
        values.add(selector.startDate());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionHistorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionHistorySelectorImpl::new,
                GitLabSubscriptionHistorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabSubscriptionHistoryChangeType.GITLAB_SUBSCRIPTION_UPDATED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        1,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
