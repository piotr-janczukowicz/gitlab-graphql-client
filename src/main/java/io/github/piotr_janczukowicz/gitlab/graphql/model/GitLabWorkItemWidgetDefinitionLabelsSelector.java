package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabWorkItemWidgetDefinitionLabelsSelector {

    boolean allowsScopedLabels();

    GitLabWorkItemWidgetType type();
}
