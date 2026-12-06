package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecretsManagerStartTrialInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabSecretsManagerStartTrialInputBuilder() {}

    public static GitLabSecretsManagerStartTrialInputBuilder builder() {
        return new GitLabSecretsManagerStartTrialInputBuilder();
    }

    public static GitLabSecretsManagerStartTrialInputBuilder builder(final GitLabSecretsManagerStartTrialInput from) {
        return new GitLabSecretsManagerStartTrialInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabSecretsManagerStartTrialInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecretsManagerStartTrialInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabSecretsManagerStartTrialInput build() {
        return new GitLabSecretsManagerStartTrialInput(clientMutationId, groupPath);
    }
}
