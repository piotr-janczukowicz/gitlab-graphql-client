package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsSelector {

    @Nullable Integer max();

    @Nullable Double mean();

    @Nullable Integer min();

    @Nullable Double quantile(GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsQuantileFilter filter);

    @Nullable Double quantile();

    @Nullable Double sum();
}
