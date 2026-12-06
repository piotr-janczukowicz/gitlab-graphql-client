package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetLinkedItemsSelector {

    @Nullable Boolean blocked();

    @Nullable Integer blockedByCount();

    @Nullable Integer blockingCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> linkedItems(
            Paging paging,
            GitLabWorkItemWidgetLinkedItemsLinkedItemsFilter filter,
            Function<GitLabLinkedWorkItemTypeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> linkedItems(
            Paging paging, Function<GitLabLinkedWorkItemTypeSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
