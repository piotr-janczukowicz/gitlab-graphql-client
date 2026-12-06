package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignCollectionSelector {

    @Nullable GitLabDesignCollectionCopyState copyState();

    <R extends @Nullable Object> @Nullable R design(
            GitLabDesignCollectionDesignFilter filter, Function<GitLabDesignSelector, R> selection);

    <R extends @Nullable Object> @Nullable R design(Function<GitLabDesignSelector, R> selection);

    <R extends @Nullable Object> @Nullable R designAtVersion(
            String id, Function<GitLabDesignAtVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> designs(
            Paging paging, GitLabDesignCollectionDesignsFilter filter, Function<GitLabDesignSelector, R> selection);

    <R extends @Nullable Object> Connection<R> designs(Paging paging, Function<GitLabDesignSelector, R> selection);

    <R extends @Nullable Object> R issue(Function<GitLabIssueSelector, R> selection);

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R version(
            GitLabDesignCollectionVersionFilter filter, Function<GitLabDesignVersionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R version(Function<GitLabDesignVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging,
            GitLabDesignCollectionVersionsFilter filter,
            Function<GitLabDesignVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabDesignVersionSelector, R> selection);
}
