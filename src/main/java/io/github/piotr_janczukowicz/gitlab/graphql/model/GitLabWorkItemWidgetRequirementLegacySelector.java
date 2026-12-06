package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetRequirementLegacySelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.9")
    @Nullable Integer legacyIid();

    @Nullable GitLabWorkItemWidgetType type();
}
