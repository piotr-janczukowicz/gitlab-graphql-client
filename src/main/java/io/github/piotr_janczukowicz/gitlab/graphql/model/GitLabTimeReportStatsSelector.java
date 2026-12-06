package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTimeReportStatsSelector {

    <R extends @Nullable Object> @Nullable R complete(Function<GitLabTimeboxMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R incomplete(Function<GitLabTimeboxMetricsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R total(Function<GitLabTimeboxMetricsSelector, R> selection);
}
