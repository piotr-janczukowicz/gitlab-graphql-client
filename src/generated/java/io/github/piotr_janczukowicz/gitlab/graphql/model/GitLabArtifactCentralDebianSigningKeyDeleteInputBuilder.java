package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder() {}

    public static GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder builder() {
        return new GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder();
    }

    public static GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder builder(final GitLabArtifactCentralDebianSigningKeyDeleteInput from) {
        return new GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralDebianSigningKeyDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabArtifactCentralDebianSigningKeyDeleteInput build() {
        return new GitLabArtifactCentralDebianSigningKeyDeleteInput(clientMutationId, id);
    }
}
