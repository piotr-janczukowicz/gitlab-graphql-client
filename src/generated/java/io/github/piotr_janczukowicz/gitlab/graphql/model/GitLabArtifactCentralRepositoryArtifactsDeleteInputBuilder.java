package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder {

    private String clientMutationId;
    private String name;

    private GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder() {}

    public static GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder builder() {
        return new GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder();
    }

    public static GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder builder(final GitLabArtifactCentralRepositoryArtifactsDeleteInput from) {
        return new GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name());
    }

    public GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralRepositoryArtifactsDeleteInput build() {
        return new GitLabArtifactCentralRepositoryArtifactsDeleteInput(clientMutationId, name);
    }
}
