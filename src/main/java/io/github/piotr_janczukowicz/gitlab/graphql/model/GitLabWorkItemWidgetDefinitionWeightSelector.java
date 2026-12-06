package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabWorkItemWidgetDefinitionWeightSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.11")
    boolean editable();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.11")
    boolean rollUp();

    GitLabWorkItemWidgetType type();
}
