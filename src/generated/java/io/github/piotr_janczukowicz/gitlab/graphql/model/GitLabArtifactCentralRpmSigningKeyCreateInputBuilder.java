package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRpmSigningKeyCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabArtifactCentralRpmSigningKeyAlgorithm algorithm;

    private GitLabArtifactCentralRpmSigningKeyCreateInputBuilder() {}

    public static GitLabArtifactCentralRpmSigningKeyCreateInputBuilder builder() {
        return new GitLabArtifactCentralRpmSigningKeyCreateInputBuilder();
    }

    public static GitLabArtifactCentralRpmSigningKeyCreateInputBuilder builder(final GitLabArtifactCentralRpmSigningKeyCreateInput from) {
        return new GitLabArtifactCentralRpmSigningKeyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .algorithm(from.algorithm());
    }

    public GitLabArtifactCentralRpmSigningKeyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRpmSigningKeyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralRpmSigningKeyCreateInputBuilder algorithm(final GitLabArtifactCentralRpmSigningKeyAlgorithm algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public GitLabArtifactCentralRpmSigningKeyCreateInput build() {
        return new GitLabArtifactCentralRpmSigningKeyCreateInput(clientMutationId, name, algorithm);
    }
}
