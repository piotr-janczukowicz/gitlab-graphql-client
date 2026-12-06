package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabErrorTrackingStackTraceSelector {

    @Nullable String absolutePath();

    @Nullable Integer columnNumber();

    <R extends @Nullable Object> List<R> context(
            Function<GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector, R> selection);

    @Nullable String filename();

    @Nullable String function();

    @Nullable Integer lineNumber();
}
