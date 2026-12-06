package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetDecisionLogSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> decisions(
            Paging paging,
            GitLabWorkItemWidgetDecisionLogDecisionsFilter filter,
            Function<GitLabWorkItemDecisionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> decisions(
            Paging paging, Function<GitLabWorkItemDecisionSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
