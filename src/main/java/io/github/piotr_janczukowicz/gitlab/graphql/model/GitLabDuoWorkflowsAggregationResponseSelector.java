package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowsAggregationResponseSelector {

    @Nullable Integer churnedUsersCount();

    <R extends @Nullable Object> @Nullable R closedMrCount(
            Function<GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R createdMrCount(
            Function<GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsSelector, R> selection);

    @Nullable Double creditsPerMergedMrRatio();

    <R extends @Nullable Object> @Nullable R creditsUsed(
            Function<GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabDuoWorkflowsAggregationResponseDimensionsSelector, R> selection);

    @Nullable Integer flowTypesCount();

    @Nullable Integer joinedUsersCount();

    <R extends @Nullable Object> @Nullable R mergedMrCount(
            Function<GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R openMrCount(
            Function<GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsSelector, R> selection);

    @Nullable Integer previousPeriodUsersCount();

    @Nullable Integer projectsCount();

    @Nullable Integer returningUsersCount();

    @Nullable Integer totalCount(GitLabDuoWorkflowsAggregationResponseTotalCountFilter filter);

    @Nullable Integer totalCount();

    @Nullable Integer usersCount();
}
