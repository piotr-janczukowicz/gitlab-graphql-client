package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCleanupPolicyLastRunUpstreamMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVirtualRegistryCleanupPolicySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"cadence\":1" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"enabled\":true" + "," + "\"failureMessage\":\"x\"" + "," + "\"keepNDaysAfterDownload\":1" + ","
            + "\"lastRunAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"lastRunDeletedEntriesCount\":1" + ","
            + "\"lastRunDeletedSize\":\"1\"" + ","
            + "\"lastRunDetailedMetrics\":{\"container\": {\"deletedEntriesCount\": 1}}" + ","
            + "\"nextRunAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"notifyOnFailure\":true" + ","
            + "\"notifyOnSuccess\":true" + "," + "\"status\":\"SCHEDULED\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabVirtualRegistryCleanupPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cadence());
        values.add(selector.createdAt());
        values.add(selector.enabled());
        values.add(selector.failureMessage());
        values.add(selector.keepNDaysAfterDownload());
        values.add(selector.lastRunAt());
        values.add(selector.lastRunDeletedEntriesCount());
        values.add(selector.lastRunDeletedSize());
        values.add(selector.lastRunDetailedMetrics(
                child -> child.container(GitLabCleanupPolicyLastRunUpstreamMetricsSelector::deletedEntriesCount)));
        values.add(selector.nextRunAt());
        values.add(selector.notifyOnFailure());
        values.add(selector.notifyOnSuccess());
        values.add(selector.status());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabVirtualRegistryCleanupPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabVirtualRegistryCleanupPolicySelectorImpl::new,
                GitLabVirtualRegistryCleanupPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        BigInteger.ONE,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        GitLabPolicyStatus.SCHEDULED,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
