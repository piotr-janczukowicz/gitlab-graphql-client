package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder() {}

    public static GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder builder() {
        return new GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder();
    }

    public static GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder builder(final GitLabArtifactCentralDebianSigningKeySetDefaultInput from) {
        return new GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralDebianSigningKeySetDefaultInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactCentralDebianSigningKeySetDefaultInput build() {
        return new GitLabArtifactCentralDebianSigningKeySetDefaultInput(clientMutationId, id);
    }
}
