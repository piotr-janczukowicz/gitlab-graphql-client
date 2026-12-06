package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSubscriptionActivateInputBuilder {

    private String clientMutationId;
    private String activationCode;

    private GitLabSubscriptionActivateInputBuilder() {}

    public static GitLabSubscriptionActivateInputBuilder builder() {
        return new GitLabSubscriptionActivateInputBuilder();
    }

    public static GitLabSubscriptionActivateInputBuilder builder(final GitLabSubscriptionActivateInput from) {
        return new GitLabSubscriptionActivateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .activationCode(from.activationCode());
    }

    public GitLabSubscriptionActivateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSubscriptionActivateInputBuilder activationCode(final String activationCode) {
        this.activationCode = activationCode;
        return this;
    }

    public GitLabSubscriptionActivateInput build() {
        return new GitLabSubscriptionActivateInput(clientMutationId, activationCode);
    }
}
