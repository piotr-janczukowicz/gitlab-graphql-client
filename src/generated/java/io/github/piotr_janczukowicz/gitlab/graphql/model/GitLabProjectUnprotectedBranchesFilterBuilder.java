package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectUnprotectedBranchesFilterBuilder {

    private String search;

    private GitLabProjectUnprotectedBranchesFilterBuilder() {}

    public static GitLabProjectUnprotectedBranchesFilterBuilder builder() {
        return new GitLabProjectUnprotectedBranchesFilterBuilder();
    }

    public static GitLabProjectUnprotectedBranchesFilterBuilder builder(final GitLabProjectUnprotectedBranchesFilter from) {
        return new GitLabProjectUnprotectedBranchesFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectUnprotectedBranchesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectUnprotectedBranchesFilter build() {
        return new GitLabProjectUnprotectedBranchesFilter(search);
    }
}
