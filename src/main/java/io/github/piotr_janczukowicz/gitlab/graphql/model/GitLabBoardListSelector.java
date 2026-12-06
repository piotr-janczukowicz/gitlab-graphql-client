package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabBoardListSelector {

    <R extends @Nullable Object> @Nullable R assignee(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Boolean collapsed();

    String id();

    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitLabBoardListIssuesFilter filter, Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitLabIssueSelector, R> selection);

    @Nullable Integer issuesCount();

    <R extends @Nullable Object> @Nullable R iteration(Function<GitLabIterationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R label(Function<GitLabLabelSelector, R> selection);

    @Nullable GitLabListLimitMetric limitMetric();

    String listType();

    @Nullable Integer maxIssueCount();

    @Nullable Integer maxIssueWeight();

    <R extends @Nullable Object> @Nullable R milestone(Function<GitLabMilestoneSelector, R> selection);

    @Nullable Integer position();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R status(Function<GitLabWorkItemStatusSelector, R> selection);

    String title();

    @Nullable BigInteger totalIssueWeight();
}
