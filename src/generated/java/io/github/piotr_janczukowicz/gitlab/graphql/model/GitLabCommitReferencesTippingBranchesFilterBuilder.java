package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitReferencesTippingBranchesFilterBuilder {

    private Integer limit;

    private GitLabCommitReferencesTippingBranchesFilterBuilder() {}

    public static GitLabCommitReferencesTippingBranchesFilterBuilder builder() {
        return new GitLabCommitReferencesTippingBranchesFilterBuilder();
    }

    public static GitLabCommitReferencesTippingBranchesFilterBuilder builder(final GitLabCommitReferencesTippingBranchesFilter from) {
        return new GitLabCommitReferencesTippingBranchesFilterBuilder()
                .limit(from.limit());
    }

    public GitLabCommitReferencesTippingBranchesFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabCommitReferencesTippingBranchesFilter build() {
        return new GitLabCommitReferencesTippingBranchesFilter(limit);
    }
}
