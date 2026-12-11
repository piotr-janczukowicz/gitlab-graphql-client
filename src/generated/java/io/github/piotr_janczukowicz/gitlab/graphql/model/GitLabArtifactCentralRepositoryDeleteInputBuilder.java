package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRepositoryDeleteInputBuilder {

    private String clientMutationId;
    private String name;

    private GitLabArtifactCentralRepositoryDeleteInputBuilder() {}

    public static GitLabArtifactCentralRepositoryDeleteInputBuilder builder() {
        return new GitLabArtifactCentralRepositoryDeleteInputBuilder();
    }

    public static GitLabArtifactCentralRepositoryDeleteInputBuilder builder(final GitLabArtifactCentralRepositoryDeleteInput from) {
        return new GitLabArtifactCentralRepositoryDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name());
    }

    public GitLabArtifactCentralRepositoryDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRepositoryDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralRepositoryDeleteInput build() {
        return new GitLabArtifactCentralRepositoryDeleteInput(clientMutationId, name);
    }
}
