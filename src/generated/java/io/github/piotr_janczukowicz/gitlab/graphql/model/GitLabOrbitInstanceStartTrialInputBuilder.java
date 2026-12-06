package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitInstanceStartTrialInputBuilder {

    private String clientMutationId;

    private GitLabOrbitInstanceStartTrialInputBuilder() {}

    public static GitLabOrbitInstanceStartTrialInputBuilder builder() {
        return new GitLabOrbitInstanceStartTrialInputBuilder();
    }

    public static GitLabOrbitInstanceStartTrialInputBuilder builder(final GitLabOrbitInstanceStartTrialInput from) {
        return new GitLabOrbitInstanceStartTrialInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabOrbitInstanceStartTrialInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrbitInstanceStartTrialInput build() {
        return new GitLabOrbitInstanceStartTrialInput(clientMutationId);
    }
}
