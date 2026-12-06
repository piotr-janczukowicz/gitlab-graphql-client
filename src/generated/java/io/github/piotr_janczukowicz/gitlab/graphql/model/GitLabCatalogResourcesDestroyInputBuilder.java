package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCatalogResourcesDestroyInputBuilder {

    private String clientMutationId;
    private String projectPath;

    private GitLabCatalogResourcesDestroyInputBuilder() {}

    public static GitLabCatalogResourcesDestroyInputBuilder builder() {
        return new GitLabCatalogResourcesDestroyInputBuilder();
    }

    public static GitLabCatalogResourcesDestroyInputBuilder builder(final GitLabCatalogResourcesDestroyInput from) {
        return new GitLabCatalogResourcesDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath());
    }

    public GitLabCatalogResourcesDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCatalogResourcesDestroyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCatalogResourcesDestroyInput build() {
        return new GitLabCatalogResourcesDestroyInput(clientMutationId, projectPath);
    }
}
