package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder {

    private String clientMutationId;
    private String name;

    private GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder() {}

    public static GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder builder(final GitLabArtifactRegistryRepositoryArtifactsDeleteInput from) {
        return new GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name());
    }

    public GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRepositoryArtifactsDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRepositoryArtifactsDeleteInput build() {
        return new GitLabArtifactRegistryRepositoryArtifactsDeleteInput(clientMutationId, name);
    }
}
