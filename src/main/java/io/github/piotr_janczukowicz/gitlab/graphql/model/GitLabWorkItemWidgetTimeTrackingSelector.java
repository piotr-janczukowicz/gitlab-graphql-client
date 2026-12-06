package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetTimeTrackingSelector {

    <R extends @Nullable Object> @Nullable R humanReadableAttributes(
            Function<GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector, R> selection);

    @Nullable Integer timeEstimate();

    <R extends @Nullable Object> Connection<R> timelogs(
            Paging paging, Function<GitLabWorkItemTimelogSelector, R> selection);

    @Nullable Integer totalTimeSpent();

    @Nullable GitLabWorkItemWidgetType type();
}
