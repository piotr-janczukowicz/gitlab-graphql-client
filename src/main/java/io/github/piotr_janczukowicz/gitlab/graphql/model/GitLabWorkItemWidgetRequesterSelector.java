package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetRequesterSelector {

    @Nullable String email();

    @Nullable GitLabWorkItemWidgetType type();
}
