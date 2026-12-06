package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecretsManagerInstanceStartTrialInputBuilder {

    private String clientMutationId;

    private GitLabSecretsManagerInstanceStartTrialInputBuilder() {}

    public static GitLabSecretsManagerInstanceStartTrialInputBuilder builder() {
        return new GitLabSecretsManagerInstanceStartTrialInputBuilder();
    }

    public static GitLabSecretsManagerInstanceStartTrialInputBuilder builder(final GitLabSecretsManagerInstanceStartTrialInput from) {
        return new GitLabSecretsManagerInstanceStartTrialInputBuilder()
                .clientMutationId(from.clientMutationId());
    }

    public GitLabSecretsManagerInstanceStartTrialInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecretsManagerInstanceStartTrialInput build() {
        return new GitLabSecretsManagerInstanceStartTrialInput(clientMutationId);
    }
}
