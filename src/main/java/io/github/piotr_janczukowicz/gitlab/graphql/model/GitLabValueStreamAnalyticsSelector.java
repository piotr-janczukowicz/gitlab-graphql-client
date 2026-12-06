package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabValueStreamAnalyticsSelector {

    <R extends @Nullable Object> @Nullable R aggregationStatus(Function<GitLabAggregationStatusSelector, R> selection);
}
