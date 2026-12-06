package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoToolCallsAggregationResponseDimensionsSelector {

    @Nullable String event();

    @Nullable String flowType();

    <R extends @Nullable Object> @Nullable R group(
            GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter filter,
            Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    @Nullable LocalDate timestamp(GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter filter);

    @Nullable LocalDate timestamp();

    @Nullable String toolAccess();

    @Nullable String toolName();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
