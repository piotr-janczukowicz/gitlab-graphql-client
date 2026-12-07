package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabArtifactRegistryRpmSigningKeyAlgorithm algorithm;

    private GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder() {}

    public static GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder builder() {
        return new GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder();
    }

    public static GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder builder(final GitLabArtifactRegistryRpmSigningKeyCreateInput from) {
        return new GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .algorithm(from.algorithm());
    }

    public GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryRpmSigningKeyCreateInputBuilder algorithm(final GitLabArtifactRegistryRpmSigningKeyAlgorithm algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public GitLabArtifactRegistryRpmSigningKeyCreateInput build() {
        return new GitLabArtifactRegistryRpmSigningKeyCreateInput(clientMutationId, name, algorithm);
    }
}
