package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabArtifactCentralDebianSigningKeyAlgorithm algorithm;

    private GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder() {}

    public static GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder builder() {
        return new GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder();
    }

    public static GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder builder(final GitLabArtifactRegistryDebianSigningKeyCreateInput from) {
        return new GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .algorithm(from.algorithm());
    }

    public GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryDebianSigningKeyCreateInputBuilder algorithm(final GitLabArtifactCentralDebianSigningKeyAlgorithm algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public GitLabArtifactRegistryDebianSigningKeyCreateInput build() {
        return new GitLabArtifactRegistryDebianSigningKeyCreateInput(clientMutationId, name, algorithm);
    }
}
