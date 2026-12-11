package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder() {}

    public static GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder builder() {
        return new GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder();
    }

    public static GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder builder(final GitLabArtifactCentralRpmSigningKeyDeleteInput from) {
        return new GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralRpmSigningKeyDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactCentralRpmSigningKeyDeleteInput build() {
        return new GitLabArtifactCentralRpmSigningKeyDeleteInput(clientMutationId, id);
    }
}
