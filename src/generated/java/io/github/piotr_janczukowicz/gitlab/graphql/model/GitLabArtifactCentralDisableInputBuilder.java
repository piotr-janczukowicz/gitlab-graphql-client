package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralDisableInputBuilder {

    private String clientMutationId;

    private GitLabArtifactCentralDisableInputBuilder() {}

    public static GitLabArtifactCentralDisableInputBuilder builder() {
        return new GitLabArtifactCentralDisableInputBuilder();
    }

    public static GitLabArtifactCentralDisableInputBuilder builder(final GitLabArtifactCentralDisableInput from) {
        return new GitLabArtifactCentralDisableInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabArtifactCentralDisableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralDisableInput build() {
        return new GitLabArtifactCentralDisableInput(clientMutationId);
    }
}
