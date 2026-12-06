package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabQueueingDelayHistorySelector {

    <R extends @Nullable Object> List<R> timeSeries(Function<GitLabQueueingHistoryTimeSeriesSelector, R> selection);
}
