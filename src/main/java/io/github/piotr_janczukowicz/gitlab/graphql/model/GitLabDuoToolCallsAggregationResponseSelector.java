package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoToolCallsAggregationResponseSelector {

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabDuoToolCallsAggregationResponseDimensionsSelector, R> selection);

    @Nullable Integer readOnlySessionsCount();

    @Nullable Integer sessionsCount();

    @Nullable Double successRate();

    @Nullable Integer totalCount();

    @Nullable Integer usersCount();

    @Nullable Integer writeSessionsCount();
}
