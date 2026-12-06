package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformFlowMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsFlowMetricsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsFlowMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformUserFlowCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFlowTypeSort;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAgentPlatformMetricsSelectorImpl implements GitLabAgentPlatformMetricsSelector {

    private final Cursor cursor;

    GitLabAgentPlatformMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount() {
        return cursor.scalar("clickDuoAgenticSubscriptionExpiredLearnMoreSessionEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount() {
        return cursor.scalar("clickDuoAgenticSubscriptionExpiredUpgradeSessionEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer createdSessionEventCount() {
        return cursor.scalar("createdSessionEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer droppedSessionEventCount() {
        return cursor.scalar("droppedSessionEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer finishedSessionEventCount() {
        return cursor.scalar("finishedSessionEventCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> flowMetrics(
            final GitLabAgentPlatformMetricsFlowMetricsFilter filter,
            final Function<GitLabAgentPlatformFlowMetricSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.list(
                "flowMetrics",
                child -> selection.apply(new GitLabAgentPlatformFlowMetricSelectorImpl(child)),
                Argument.of("sort", "FlowTypeSort", filter.sort(), GitLabFlowTypeSort::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> flowMetrics(
            final Function<GitLabAgentPlatformFlowMetricSelector, R> selection) {
        return flowMetrics(
                GitLabAgentPlatformMetricsFlowMetricsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable Integer resumedSessionEventCount() {
        return cursor.scalar("resumedSessionEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer startedSessionEventCount() {
        return cursor.scalar("startedSessionEventCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer stoppedSessionEventCount() {
        return cursor.scalar("stoppedSessionEventCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userFlowCounts(
            final Paging paging, final Function<GitLabAgentPlatformUserFlowCountSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "userFlowCounts",
                child -> selection.apply(new GitLabAgentPlatformUserFlowCountSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount() {
        return cursor.scalar("viewDuoAgenticSubscriptionExpiredEmptyStateSessionEventCount", LeafType.INT);
    }
}
