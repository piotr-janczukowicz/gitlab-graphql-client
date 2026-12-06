package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetDevelopmentSelector {

    <R extends @Nullable Object> Connection<R> closingMergeRequests(
            Paging paging, Function<GitLabWorkItemClosingMergeRequestSelector, R> selection);

    int closingMergeRequestsCount();

    <R extends @Nullable Object> Connection<R> featureFlags(
            Paging paging, Function<GitLabFeatureFlagSelector, R> selection);

    <R extends @Nullable Object> Connection<R> relatedBranches(
            Paging paging, Function<GitLabWorkItemRelatedBranchSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> relatedMergeRequests(
            Paging paging, Function<GitLabMergeRequestSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();

    boolean willAutoCloseByMergeRequest();
}
