package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetColorSelector {

    @Nullable String color();

    @Nullable String textColor();

    @Nullable GitLabWorkItemWidgetType type();
}
