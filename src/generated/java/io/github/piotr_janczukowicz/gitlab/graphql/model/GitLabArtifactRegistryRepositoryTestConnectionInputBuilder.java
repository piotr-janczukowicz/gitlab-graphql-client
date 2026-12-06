package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRepositoryTestConnectionInputBuilder {

    private String clientMutationId;
    private String name;

    private GitLabArtifactRegistryRepositoryTestConnectionInputBuilder() {}

    public static GitLabArtifactRegistryRepositoryTestConnectionInputBuilder builder() {
        return new GitLabArtifactRegistryRepositoryTestConnectionInputBuilder();
    }

    public static GitLabArtifactRegistryRepositoryTestConnectionInputBuilder builder(final GitLabArtifactRegistryRepositoryTestConnectionInput from) {
        return new GitLabArtifactRegistryRepositoryTestConnectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name());
    }

    public GitLabArtifactRegistryRepositoryTestConnectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRepositoryTestConnectionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRepositoryTestConnectionInput build() {
        return new GitLabArtifactRegistryRepositoryTestConnectionInput(clientMutationId, name);
    }
}
