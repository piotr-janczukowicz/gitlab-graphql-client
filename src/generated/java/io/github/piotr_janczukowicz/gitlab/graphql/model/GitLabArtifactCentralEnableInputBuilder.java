package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralEnableInputBuilder {

    private String clientMutationId;

    private GitLabArtifactCentralEnableInputBuilder() {}

    public static GitLabArtifactCentralEnableInputBuilder builder() {
        return new GitLabArtifactCentralEnableInputBuilder();
    }

    public static GitLabArtifactCentralEnableInputBuilder builder(final GitLabArtifactCentralEnableInput from) {
        return new GitLabArtifactCentralEnableInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabArtifactCentralEnableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralEnableInput build() {
        return new GitLabArtifactCentralEnableInput(clientMutationId);
    }
}
