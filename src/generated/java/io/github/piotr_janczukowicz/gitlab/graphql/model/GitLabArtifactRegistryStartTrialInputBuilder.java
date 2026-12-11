package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryStartTrialInputBuilder {

    private String clientMutationId;

    private GitLabArtifactRegistryStartTrialInputBuilder() {}

    public static GitLabArtifactRegistryStartTrialInputBuilder builder() {
        return new GitLabArtifactRegistryStartTrialInputBuilder();
    }

    public static GitLabArtifactRegistryStartTrialInputBuilder builder(final GitLabArtifactRegistryStartTrialInput from) {
        return new GitLabArtifactRegistryStartTrialInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabArtifactRegistryStartTrialInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryStartTrialInput build() {
        return new GitLabArtifactRegistryStartTrialInput(clientMutationId);
    }
}
