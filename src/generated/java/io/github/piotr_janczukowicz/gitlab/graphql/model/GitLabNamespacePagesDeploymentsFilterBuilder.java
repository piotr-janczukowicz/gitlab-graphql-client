package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespacePagesDeploymentsFilterBuilder {

    private Boolean active;
    private GitLabSort sort;
    private Boolean versioned;

    private GitLabNamespacePagesDeploymentsFilterBuilder() {}

    public static GitLabNamespacePagesDeploymentsFilterBuilder builder() {
        return new GitLabNamespacePagesDeploymentsFilterBuilder();
    }

    public static GitLabNamespacePagesDeploymentsFilterBuilder builder(final GitLabNamespacePagesDeploymentsFilter from) {
        return new GitLabNamespacePagesDeploymentsFilterBuilder()
                .active(from.active())
                .sort(from.sort())
                .versioned(from.versioned());
    }

    public GitLabNamespacePagesDeploymentsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabNamespacePagesDeploymentsFilterBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespacePagesDeploymentsFilterBuilder versioned(final Boolean versioned) {
        this.versioned = versioned;
        return this;
    }

    public GitLabNamespacePagesDeploymentsFilter build() {
        return new GitLabNamespacePagesDeploymentsFilter(active, sort, versioned);
    }
}
