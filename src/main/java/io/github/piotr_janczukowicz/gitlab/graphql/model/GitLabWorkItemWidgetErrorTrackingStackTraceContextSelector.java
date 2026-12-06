package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector {

    @Nullable String line();

    @Nullable Integer lineNumber();
}
