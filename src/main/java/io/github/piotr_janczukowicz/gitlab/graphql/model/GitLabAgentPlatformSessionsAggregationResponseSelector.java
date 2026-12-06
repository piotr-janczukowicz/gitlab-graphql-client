package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAgentPlatformSessionsAggregationResponseSelector {

    @Nullable Double completionRate();

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duration(
            Function<GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelector, R> selection);

    @Nullable Double durationQuantile(GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter filter);

    @Nullable Double durationQuantile();

    @Nullable Integer featuresCount();

    @Nullable Integer finishedCount();

    @Nullable Double meanDuration();

    @Nullable Integer totalCount();

    @Nullable Integer usersCount();
}
