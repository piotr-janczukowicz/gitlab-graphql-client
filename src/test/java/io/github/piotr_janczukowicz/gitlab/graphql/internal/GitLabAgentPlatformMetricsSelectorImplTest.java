package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformFlowMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsFlowMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformUserFlowCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFlowTypeSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentPlatformMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount\":1"
            + "," + "\"clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount\":1" + ","
            + "\"createdSessionEventCount\":1" + "," + "\"droppedSessionEventCount\":1" + ","
            + "\"finishedSessionEventCount\":1" + "," + "\"flowMetrics\":[{\"completionRate\": 1.5}]" + ","
            + "\"resumedSessionEventCount\":1" + "," + "\"startedSessionEventCount\":1" + ","
            + "\"stoppedSessionEventCount\":1" + ","
            + "\"userFlowCounts\":{\"nodes\": [{\"flowType\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAgentPlatformMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount());
        values.add(selector.clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount());
        values.add(selector.createdSessionEventCount());
        values.add(selector.droppedSessionEventCount());
        values.add(selector.finishedSessionEventCount());
        values.add(selector.flowMetrics(
                GitLabAgentPlatformMetricsFlowMetricsFilterBuilder.builder()
                        .sort(GitLabFlowTypeSort.SESSIONS_COUNT_ASC)
                        .build(),
                GitLabAgentPlatformFlowMetricSelector::completionRate));
        values.add(selector.resumedSessionEventCount());
        values.add(selector.startedSessionEventCount());
        values.add(selector.stoppedSessionEventCount());
        values.add(selector.userFlowCounts(Paging.first(1), GitLabAgentPlatformUserFlowCountSelector::flowType));
        values.add(selector.viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAgentPlatformMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.flowMetrics(GitLabAgentPlatformFlowMetricSelector::completionRate));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformMetricsSelectorImpl::new,
                GitLabAgentPlatformMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(1, 1, 1, 1, 1, List.of(1.5), 1, 1, 1, new Connection<>(List.of("x"), false, null), 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformMetricsSelectorImpl::new,
                GitLabAgentPlatformMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(1.5));
    }
}
