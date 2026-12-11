package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDoraMetricsAggregationResponseDimensionsSelector {

    @Nullable LocalDate date(GitLabDoraMetricsAggregationResponseDimensionsDateFilter filter);

    @Nullable LocalDate date();

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabEnvironmentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(
            GitLabDoraMetricsAggregationResponseDimensionsGroupFilter filter,
            Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);
}
