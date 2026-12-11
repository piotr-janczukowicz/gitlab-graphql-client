package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRepositoryTestConnectionInputBuilder {

    private String clientMutationId;
    private String name;

    private GitLabArtifactCentralRepositoryTestConnectionInputBuilder() {}

    public static GitLabArtifactCentralRepositoryTestConnectionInputBuilder builder() {
        return new GitLabArtifactCentralRepositoryTestConnectionInputBuilder();
    }

    public static GitLabArtifactCentralRepositoryTestConnectionInputBuilder builder(final GitLabArtifactCentralRepositoryTestConnectionInput from) {
        return new GitLabArtifactCentralRepositoryTestConnectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name());
    }

    public GitLabArtifactCentralRepositoryTestConnectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRepositoryTestConnectionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralRepositoryTestConnectionInput build() {
        return new GitLabArtifactCentralRepositoryTestConnectionInput(clientMutationId, name);
    }
}
