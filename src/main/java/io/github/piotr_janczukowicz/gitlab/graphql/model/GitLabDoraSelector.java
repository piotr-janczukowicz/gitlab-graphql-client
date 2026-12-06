package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDoraSelector {

    <R extends @Nullable Object> List<R> metrics(
            GitLabDoraMetricsFilter filter, Function<GitLabDoraMetricSelector, R> selection);

    <R extends @Nullable Object> List<R> metrics(Function<GitLabDoraMetricSelector, R> selection);
}
