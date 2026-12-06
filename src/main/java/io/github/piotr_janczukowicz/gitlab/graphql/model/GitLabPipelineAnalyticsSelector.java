package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPipelineAnalyticsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aggregate(Function<GitLabPipelineAnalyticsPeriodSelector, R> selection);

    List<String> monthPipelinesLabels();

    List<Integer> monthPipelinesSuccessful();

    List<Integer> monthPipelinesTotals();

    List<String> pipelineTimesLabels();

    List<Integer> pipelineTimesValues();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> timeSeries(
            GitLabAnalyticsAggregationPeriod period, Function<GitLabPipelineAnalyticsPeriodSelector, R> selection);

    List<String> weekPipelinesLabels();

    List<Integer> weekPipelinesSuccessful();

    List<Integer> weekPipelinesTotals();

    List<String> yearPipelinesLabels();

    List<Integer> yearPipelinesSuccessful();

    List<Integer> yearPipelinesTotals();
}
