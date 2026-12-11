package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralStartTrialInputBuilder {

    private String clientMutationId;

    private GitLabArtifactCentralStartTrialInputBuilder() {}

    public static GitLabArtifactCentralStartTrialInputBuilder builder() {
        return new GitLabArtifactCentralStartTrialInputBuilder();
    }

    public static GitLabArtifactCentralStartTrialInputBuilder builder(final GitLabArtifactCentralStartTrialInput from) {
        return new GitLabArtifactCentralStartTrialInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabArtifactCentralStartTrialInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralStartTrialInput build() {
        return new GitLabArtifactCentralStartTrialInput(clientMutationId);
    }
}
