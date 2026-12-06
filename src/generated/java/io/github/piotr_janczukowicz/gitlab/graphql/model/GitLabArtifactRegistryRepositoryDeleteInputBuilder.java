package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRepositoryDeleteInputBuilder {

    private String clientMutationId;
    private String name;

    private GitLabArtifactRegistryRepositoryDeleteInputBuilder() {}

    public static GitLabArtifactRegistryRepositoryDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryRepositoryDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryRepositoryDeleteInputBuilder builder(final GitLabArtifactRegistryRepositoryDeleteInput from) {
        return new GitLabArtifactRegistryRepositoryDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name());
    }

    public GitLabArtifactRegistryRepositoryDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRepositoryDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRepositoryDeleteInput build() {
        return new GitLabArtifactRegistryRepositoryDeleteInput(clientMutationId, name);
    }
}
