package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitParentNamesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesContainingBranchesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesContainingBranchesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesContainingTagsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesContainingTagsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesTippingBranchesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesTippingBranchesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesTippingTagsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitReferencesTippingTagsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCommitReferencesSelectorImpl implements GitLabCommitReferencesSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String PARAM_FILTER = "filter";
    private static final String LIMIT = "limit";

    private final Cursor cursor;

    GitLabCommitReferencesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containingBranches(
            final GitLabCommitReferencesContainingBranchesFilter filter,
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "containingBranches",
                child -> selection.apply(new GitLabCommitParentNamesSelectorImpl(child)),
                Argument.of("excludeTipped", "Boolean!", filter.excludeTipped()),
                Argument.of(LIMIT, TYPE_INT_NON_NULL, filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containingBranches(
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        return containingBranches(
                GitLabCommitReferencesContainingBranchesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containingTags(
            final GitLabCommitReferencesContainingTagsFilter filter,
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "containingTags",
                child -> selection.apply(new GitLabCommitParentNamesSelectorImpl(child)),
                Argument.of("excludeTipped", "Boolean!", filter.excludeTipped()),
                Argument.of(LIMIT, TYPE_INT_NON_NULL, filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containingTags(
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        return containingTags(
                GitLabCommitReferencesContainingTagsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tippingBranches(
            final GitLabCommitReferencesTippingBranchesFilter filter,
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "tippingBranches",
                child -> selection.apply(new GitLabCommitParentNamesSelectorImpl(child)),
                Argument.of(LIMIT, TYPE_INT_NON_NULL, filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tippingBranches(
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        return tippingBranches(
                GitLabCommitReferencesTippingBranchesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tippingTags(
            final GitLabCommitReferencesTippingTagsFilter filter,
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "tippingTags",
                child -> selection.apply(new GitLabCommitParentNamesSelectorImpl(child)),
                Argument.of(LIMIT, TYPE_INT_NON_NULL, filter.limit()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tippingTags(
            final Function<GitLabCommitParentNamesSelector, R> selection) {
        return tippingTags(
                GitLabCommitReferencesTippingTagsFilterBuilder.builder().build(), selection);
    }
}
