package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralDebianSigningKeyCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabArtifactCentralDebianSigningKeyAlgorithm algorithm;

    private GitLabArtifactCentralDebianSigningKeyCreateInputBuilder() {}

    public static GitLabArtifactCentralDebianSigningKeyCreateInputBuilder builder() {
        return new GitLabArtifactCentralDebianSigningKeyCreateInputBuilder();
    }

    public static GitLabArtifactCentralDebianSigningKeyCreateInputBuilder builder(final GitLabArtifactCentralDebianSigningKeyCreateInput from) {
        return new GitLabArtifactCentralDebianSigningKeyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .algorithm(from.algorithm());
    }

    public GitLabArtifactCentralDebianSigningKeyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralDebianSigningKeyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralDebianSigningKeyCreateInputBuilder algorithm(final GitLabArtifactCentralDebianSigningKeyAlgorithm algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public GitLabArtifactCentralDebianSigningKeyCreateInput build() {
        return new GitLabArtifactCentralDebianSigningKeyCreateInput(clientMutationId, name, algorithm);
    }
}
