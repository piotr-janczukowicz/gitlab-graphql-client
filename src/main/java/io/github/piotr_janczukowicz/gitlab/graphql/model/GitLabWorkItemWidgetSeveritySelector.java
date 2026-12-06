package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetSeveritySelector {

    @Nullable GitLabIssuableSeverity severity();

    @Nullable GitLabWorkItemWidgetType type();
}
