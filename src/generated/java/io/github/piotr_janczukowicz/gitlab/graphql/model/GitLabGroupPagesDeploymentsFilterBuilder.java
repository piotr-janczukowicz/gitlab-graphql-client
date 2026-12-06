package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupPagesDeploymentsFilterBuilder {

    private Boolean active;
    private GitLabSort sort;
    private Boolean versioned;

    private GitLabGroupPagesDeploymentsFilterBuilder() {}

    public static GitLabGroupPagesDeploymentsFilterBuilder builder() {
        return new GitLabGroupPagesDeploymentsFilterBuilder();
    }

    public static GitLabGroupPagesDeploymentsFilterBuilder builder(final GitLabGroupPagesDeploymentsFilter from) {
        return new GitLabGroupPagesDeploymentsFilterBuilder()
                .active(from.active())
                .sort(from.sort())
                .versioned(from.versioned());
    }

    public GitLabGroupPagesDeploymentsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupPagesDeploymentsFilterBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupPagesDeploymentsFilterBuilder versioned(final Boolean versioned) {
        this.versioned = versioned;
        return this;
    }

    public GitLabGroupPagesDeploymentsFilter build() {
        return new GitLabGroupPagesDeploymentsFilter(active, sort, versioned);
    }
}
