package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPagesDeploymentsFilterBuilder {

    private Boolean active;
    private GitLabSort sort;
    private Boolean versioned;

    private GitLabProjectPagesDeploymentsFilterBuilder() {}

    public static GitLabProjectPagesDeploymentsFilterBuilder builder() {
        return new GitLabProjectPagesDeploymentsFilterBuilder();
    }

    public static GitLabProjectPagesDeploymentsFilterBuilder builder(final GitLabProjectPagesDeploymentsFilter from) {
        return new GitLabProjectPagesDeploymentsFilterBuilder()
                .active(from.active())
                .sort(from.sort())
                .versioned(from.versioned());
    }

    public GitLabProjectPagesDeploymentsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectPagesDeploymentsFilterBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPagesDeploymentsFilterBuilder versioned(final Boolean versioned) {
        this.versioned = versioned;
        return this;
    }

    public GitLabProjectPagesDeploymentsFilter build() {
        return new GitLabProjectPagesDeploymentsFilter(active, sort, versioned);
    }
}
