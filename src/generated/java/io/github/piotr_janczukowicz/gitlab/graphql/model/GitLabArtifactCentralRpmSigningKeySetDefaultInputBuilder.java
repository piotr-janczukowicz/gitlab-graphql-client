package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder() {}

    public static GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder builder() {
        return new GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder();
    }

    public static GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder builder(final GitLabArtifactCentralRpmSigningKeySetDefaultInput from) {
        return new GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRpmSigningKeySetDefaultInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactCentralRpmSigningKeySetDefaultInput build() {
        return new GitLabArtifactCentralRpmSigningKeySetDefaultInput(clientMutationId, id);
    }
}
