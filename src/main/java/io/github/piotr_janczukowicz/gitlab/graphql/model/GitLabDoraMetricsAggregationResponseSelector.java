package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDoraMetricsAggregationResponseSelector {

    @Nullable Double changeFailureRate();

    @Nullable Integer deploymentCountSum();

    @Nullable Double deploymentFrequency();

    <R extends @Nullable Object> @Nullable R dimensions(
            Function<GitLabDoraMetricsAggregationResponseDimensionsSelector, R> selection);

    @Nullable Double leadTimeForChangesQuantile(GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter filter);

    @Nullable Double leadTimeForChangesQuantile();

    @Nullable Double timeToRestoreServiceQuantile(GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter filter);

    @Nullable Double timeToRestoreServiceQuantile();

    @Nullable Integer totalCount();
}
