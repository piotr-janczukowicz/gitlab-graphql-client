package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeploymentsOrderByInputBuilder {

    private GitLabSortDirectionEnum createdAt;
    private GitLabSortDirectionEnum finishedAt;

    private GitLabDeploymentsOrderByInputBuilder() {}

    public static GitLabDeploymentsOrderByInputBuilder builder() {
        return new GitLabDeploymentsOrderByInputBuilder();
    }

    public static GitLabDeploymentsOrderByInputBuilder builder(final GitLabDeploymentsOrderByInput from) {
        return new GitLabDeploymentsOrderByInputBuilder()
                .createdAt(from.createdAt())
                .finishedAt(from.finishedAt());
    }

    public GitLabDeploymentsOrderByInputBuilder createdAt(final GitLabSortDirectionEnum createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabDeploymentsOrderByInputBuilder finishedAt(final GitLabSortDirectionEnum finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabDeploymentsOrderByInput build() {
        return new GitLabDeploymentsOrderByInput(createdAt, finishedAt);
    }
}
