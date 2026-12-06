package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetDefinitionHierarchySelector {

    <R extends @Nullable Object> Connection<R> allowedChildTypes(
            Paging paging, Function<GitLabWorkItemTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> allowedParentTypes(
            Paging paging, Function<GitLabWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean autoExpandTreeOnMove();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean propagatesMilestone();

    GitLabWorkItemWidgetType type();
}
