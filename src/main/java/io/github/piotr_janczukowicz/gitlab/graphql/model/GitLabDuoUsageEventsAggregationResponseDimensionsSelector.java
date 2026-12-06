package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoUsageEventsAggregationResponseDimensionsSelector {

    @Nullable String event();

    @Nullable String feature();

    @Nullable String flowType();

    <R extends @Nullable Object> @Nullable R group(
            GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter filter,
            Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    @Nullable LocalDate timestamp(GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter filter);

    @Nullable LocalDate timestamp();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
