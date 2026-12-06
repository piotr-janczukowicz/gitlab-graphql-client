package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCommitReferencesSelector {

    <R extends @Nullable Object> @Nullable R containingBranches(
            GitLabCommitReferencesContainingBranchesFilter filter,
            Function<GitLabCommitParentNamesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R containingBranches(Function<GitLabCommitParentNamesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R containingTags(
            GitLabCommitReferencesContainingTagsFilter filter, Function<GitLabCommitParentNamesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R containingTags(Function<GitLabCommitParentNamesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tippingBranches(
            GitLabCommitReferencesTippingBranchesFilter filter, Function<GitLabCommitParentNamesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tippingBranches(Function<GitLabCommitParentNamesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tippingTags(
            GitLabCommitReferencesTippingTagsFilter filter, Function<GitLabCommitParentNamesSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tippingTags(Function<GitLabCommitParentNamesSelector, R> selection);
}
