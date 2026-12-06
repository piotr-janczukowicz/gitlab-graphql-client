package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentPlatformUserMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agentPlatformSessionCreatedEventCount\":1" + ","
            + "\"agentPlatformSessionDroppedEventCount\":1" + "," + "\"agentPlatformSessionFinishedEventCount\":1" + ","
            + "\"agentPlatformSessionInputRequiredEventCount\":1" + "," + "\"agentPlatformSessionResumedEventCount\":1"
            + "," + "\"agentPlatformSessionStartedEventCount\":1" + "," + "\"agentPlatformSessionStoppedEventCount\":1"
            + "," + "\"clickDuoAgenticSubscriptionExpiredLearnMoreEventCount\":1" + ","
            + "\"clickDuoAgenticSubscriptionExpiredUpgradeEventCount\":1" + "," + "\"lastDuoActivityOn\":\"2024-05-01\""
            + "," + "\"totalEventCount\":1" + "," + "\"viewDuoAgenticSubscriptionExpiredEmptyStateEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAgentPlatformUserMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPlatformSessionCreatedEventCount());
        values.add(selector.agentPlatformSessionDroppedEventCount());
        values.add(selector.agentPlatformSessionFinishedEventCount());
        values.add(selector.agentPlatformSessionInputRequiredEventCount());
        values.add(selector.agentPlatformSessionResumedEventCount());
        values.add(selector.agentPlatformSessionStartedEventCount());
        values.add(selector.agentPlatformSessionStoppedEventCount());
        values.add(selector.clickDuoAgenticSubscriptionExpiredLearnMoreEventCount());
        values.add(selector.clickDuoAgenticSubscriptionExpiredUpgradeEventCount());
        values.add(selector.lastDuoActivityOn());
        values.add(selector.totalEventCount());
        values.add(selector.viewDuoAgenticSubscriptionExpiredEmptyStateEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformUserMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformUserMetricsSelectorImpl::new,
                GitLabAgentPlatformUserMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, 1, 1, 1, 1, LocalDate.of(2024, 5, 1), 1, 1);
    }
}
