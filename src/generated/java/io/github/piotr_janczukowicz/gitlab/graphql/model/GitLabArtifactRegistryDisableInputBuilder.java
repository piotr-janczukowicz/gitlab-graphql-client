package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryDisableInputBuilder {

    private String clientMutationId;

    private GitLabArtifactRegistryDisableInputBuilder() {}

    public static GitLabArtifactRegistryDisableInputBuilder builder() {
        return new GitLabArtifactRegistryDisableInputBuilder();
    }

    public static GitLabArtifactRegistryDisableInputBuilder builder(final GitLabArtifactRegistryDisableInput from) {
        return new GitLabArtifactRegistryDisableInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabArtifactRegistryDisableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryDisableInput build() {
        return new GitLabArtifactRegistryDisableInput(clientMutationId);
    }
}
