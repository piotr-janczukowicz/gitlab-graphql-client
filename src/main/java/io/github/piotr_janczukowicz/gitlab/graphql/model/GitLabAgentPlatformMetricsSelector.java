package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAgentPlatformMetricsSelector {

    @Nullable Integer clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount();

    @Nullable Integer clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount();

    @Nullable Integer createdSessionEventCount();

    @Nullable Integer droppedSessionEventCount();

    @Nullable Integer finishedSessionEventCount();

    <R extends @Nullable Object> List<R> flowMetrics(
            GitLabAgentPlatformMetricsFlowMetricsFilter filter,
            Function<GitLabAgentPlatformFlowMetricSelector, R> selection);

    <R extends @Nullable Object> List<R> flowMetrics(Function<GitLabAgentPlatformFlowMetricSelector, R> selection);

    @Nullable Integer resumedSessionEventCount();

    @Nullable Integer startedSessionEventCount();

    @Nullable Integer stoppedSessionEventCount();

    <R extends @Nullable Object> Connection<R> userFlowCounts(
            Paging paging, Function<GitLabAgentPlatformUserFlowCountSelector, R> selection);

    @Nullable Integer viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount();
}
