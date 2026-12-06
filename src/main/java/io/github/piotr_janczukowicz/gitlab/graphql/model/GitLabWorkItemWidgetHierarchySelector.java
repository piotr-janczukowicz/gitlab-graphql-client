package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetHierarchySelector {

    <R extends @Nullable Object> Connection<R> ancestors(Paging paging, Function<GitLabWorkItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> children(
            Paging paging,
            GitLabWorkItemWidgetHierarchyChildrenFilter filter,
            Function<GitLabWorkItemSelector, R> selection);

    <R extends @Nullable Object> Connection<R> children(Paging paging, Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> depthLimitReachedByType(
            Function<GitLabWorkItemTypeDepthLimitReachedByTypeSelector, R> selection);

    boolean hasChildren();

    boolean hasParent();

    <R extends @Nullable Object> @Nullable R parent(Function<GitLabWorkItemSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> rolledUpCountsByType(
            Function<GitLabWorkItemTypeCountsByStateSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
