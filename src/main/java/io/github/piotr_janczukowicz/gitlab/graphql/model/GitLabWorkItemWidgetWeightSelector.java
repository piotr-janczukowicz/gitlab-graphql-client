package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetWeightSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer rolledUpCompletedWeight();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer rolledUpWeight();

    @Nullable GitLabWorkItemWidgetType type();

    @Nullable Integer weight();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.11")
    <R extends @Nullable Object> @Nullable R widgetDefinition(
            Function<GitLabWorkItemWidgetDefinitionWeightSelector, R> selection);
}
