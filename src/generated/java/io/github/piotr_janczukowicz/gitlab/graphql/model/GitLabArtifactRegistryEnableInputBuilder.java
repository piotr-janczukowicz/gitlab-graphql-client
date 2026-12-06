package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryEnableInputBuilder {

    private String clientMutationId;

    private GitLabArtifactRegistryEnableInputBuilder() {}

    public static GitLabArtifactRegistryEnableInputBuilder builder() {
        return new GitLabArtifactRegistryEnableInputBuilder();
    }

    public static GitLabArtifactRegistryEnableInputBuilder builder(final GitLabArtifactRegistryEnableInput from) {
        return new GitLabArtifactRegistryEnableInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabArtifactRegistryEnableInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryEnableInput build() {
        return new GitLabArtifactRegistryEnableInput(clientMutationId);
    }
}
