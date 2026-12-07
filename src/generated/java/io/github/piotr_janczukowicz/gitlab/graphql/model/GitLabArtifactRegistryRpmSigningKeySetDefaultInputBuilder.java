package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder() {}

    public static GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder builder() {
        return new GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder();
    }

    public static GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder builder(final GitLabArtifactRegistryRpmSigningKeySetDefaultInput from) {
        return new GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRpmSigningKeySetDefaultInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactRegistryRpmSigningKeySetDefaultInput build() {
        return new GitLabArtifactRegistryRpmSigningKeySetDefaultInput(clientMutationId, id);
    }
}
