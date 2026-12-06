package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTreeSelector {

    <R extends @Nullable Object> Connection<R> blobs(Paging paging, Function<GitLabBlobSelector, R> selection);

    <R extends @Nullable Object> @Nullable R lastCommit(
            GitLabTreeLastCommitFilter filter, Function<GitLabCommitSelector, R> selection);

    <R extends @Nullable Object> @Nullable R lastCommit(Function<GitLabCommitSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String permalinkPath();

    <R extends @Nullable Object> Connection<R> submodules(
            Paging paging, Function<GitLabSubmoduleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> trees(Paging paging, Function<GitLabTreeEntrySelector, R> selection);
}
