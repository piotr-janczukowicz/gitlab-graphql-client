package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder() {}

    public static GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder builder(final GitLabArtifactRegistryRpmSigningKeyDeleteInput from) {
        return new GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRpmSigningKeyDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactRegistryRpmSigningKeyDeleteInput build() {
        return new GitLabArtifactRegistryRpmSigningKeyDeleteInput(clientMutationId, id);
    }
}
