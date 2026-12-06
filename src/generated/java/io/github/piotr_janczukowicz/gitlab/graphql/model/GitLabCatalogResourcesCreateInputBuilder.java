package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCatalogResourcesCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabCatalogResourcesCreateInputBuilder() {}

    public static GitLabCatalogResourcesCreateInputBuilder builder() {
        return new GitLabCatalogResourcesCreateInputBuilder();
    }

    public static GitLabCatalogResourcesCreateInputBuilder builder(final GitLabCatalogResourcesCreateInput from) {
        return new GitLabCatalogResourcesCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabCatalogResourcesCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCatalogResourcesCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCatalogResourcesCreateInput build() {
        return new GitLabCatalogResourcesCreateInput(clientMutationId, projectPath);
    }
}
