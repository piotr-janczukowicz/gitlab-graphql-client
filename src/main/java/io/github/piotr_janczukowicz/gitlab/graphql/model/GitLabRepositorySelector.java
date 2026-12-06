package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabRepositorySelector {

    <R extends @Nullable Object> Connection<R> blobs(
            List<String> paths,
            Paging paging,
            GitLabRepositoryBlobsFilter filter,
            Function<GitLabRepositoryBlobSelector, R> selection);

    <R extends @Nullable Object> Connection<R> blobs(
            List<String> paths, Paging paging, Function<GitLabRepositoryBlobSelector, R> selection);

    int branchCount();

    List<String> branchNames(String searchPattern, int offset, int limit);

    @Nullable String codeOwnersPath(GitLabRepositoryCodeOwnersPathFilter filter);

    @Nullable String codeOwnersPath();

    <R extends @Nullable Object> @Nullable R commit(String ref, Function<GitLabCommitSelector, R> selection);

    int commitCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> commits(
            String ref,
            Paging paging,
            GitLabRepositoryCommitsFilter filter,
            Function<GitLabCommitSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> commits(
            String ref, Paging paging, Function<GitLabCommitSelector, R> selection);

    @Nullable String diskPath();

    @Nullable Boolean divergedFromUpstream(String ref);

    boolean empty();

    boolean exists();

    <R extends @Nullable Object> @Nullable R lastCommit(
            GitLabRepositoryLastCommitFilter filter, Function<GitLabCommitSelector, R> selection);

    <R extends @Nullable Object> @Nullable R lastCommit(Function<GitLabCommitSelector, R> selection);

    <R extends @Nullable Object> Connection<R> paginatedTree(
            Paging paging, GitLabRepositoryPaginatedTreeFilter filter, Function<GitLabTreeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> paginatedTree(Paging paging, Function<GitLabTreeSelector, R> selection);

    @Nullable String rootRef();

    int tagCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> tags(
            Paging paging, GitLabRepositoryTagsFilter filter, Function<GitLabTagSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> tags(Paging paging, Function<GitLabTagSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tree(
            GitLabRepositoryTreeFilter filter, Function<GitLabTreeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tree(Function<GitLabTreeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R validateCodeownerFile(
            GitLabRepositoryValidateCodeownerFileFilter filter,
            Function<GitLabRepositoryCodeownerValidationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R validateCodeownerFile(
            Function<GitLabRepositoryCodeownerValidationSelector, R> selection);
}
