package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector {

    @Nullable Double max();

    @Nullable Double mean();

    @Nullable Double min();

    @Nullable Double quantile(GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsQuantileFilter filter);

    @Nullable Double quantile();

    @Nullable Double sum();
}
