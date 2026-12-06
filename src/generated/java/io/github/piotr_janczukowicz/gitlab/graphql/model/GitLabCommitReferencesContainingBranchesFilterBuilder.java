package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitReferencesContainingBranchesFilterBuilder {

    private Boolean excludeTipped;
    private Integer limit;

    private GitLabCommitReferencesContainingBranchesFilterBuilder() {}

    public static GitLabCommitReferencesContainingBranchesFilterBuilder builder() {
        return new GitLabCommitReferencesContainingBranchesFilterBuilder();
    }

    public static GitLabCommitReferencesContainingBranchesFilterBuilder builder(final GitLabCommitReferencesContainingBranchesFilter from) {
        return new GitLabCommitReferencesContainingBranchesFilterBuilder()
                .excludeTipped(from.excludeTipped())
                .limit(from.limit());
    }

    public GitLabCommitReferencesContainingBranchesFilterBuilder excludeTipped(final Boolean excludeTipped) {
        this.excludeTipped = excludeTipped;
        return this;
    }

    public GitLabCommitReferencesContainingBranchesFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabCommitReferencesContainingBranchesFilter build() {
        return new GitLabCommitReferencesContainingBranchesFilter(excludeTipped, limit);
    }
}
