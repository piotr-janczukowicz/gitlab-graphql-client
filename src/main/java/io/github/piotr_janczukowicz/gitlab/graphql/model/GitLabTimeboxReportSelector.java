package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTimeboxReportSelector {

    <R extends @Nullable Object> List<R> burnupTimeSeries(Function<GitLabBurnupChartDailyTotalsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R error(Function<GitLabTimeboxReportErrorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R stats(Function<GitLabTimeReportStatsSelector, R> selection);
}
