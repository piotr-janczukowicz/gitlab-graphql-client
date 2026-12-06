package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMergeRequestsAggregationResponseDimensionsSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    @Nullable LocalDate createdAt(GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilter filter);

    @Nullable LocalDate createdAt();

    @Nullable Boolean createdByDuo();

    <R extends @Nullable Object> @Nullable R group(
            GitLabMergeRequestsAggregationResponseDimensionsGroupFilter filter,
            Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    @Nullable LocalDate metricMergedAt(GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilter filter);

    @Nullable LocalDate metricMergedAt();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String stateId();

    @Nullable String targetBranch();
}
