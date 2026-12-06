package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSubscriptionDeleteInputBuilder {

    private String clientMutationId;
    private String subscriptionId;

    private GitLabProjectSubscriptionDeleteInputBuilder() {}

    public static GitLabProjectSubscriptionDeleteInputBuilder builder() {
        return new GitLabProjectSubscriptionDeleteInputBuilder();
    }

    public static GitLabProjectSubscriptionDeleteInputBuilder builder(final GitLabProjectSubscriptionDeleteInput from) {
        return new GitLabProjectSubscriptionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .subscriptionId(from.subscriptionId());
    }

    public GitLabProjectSubscriptionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSubscriptionDeleteInputBuilder subscriptionId(final String subscriptionId) {
        this.subscriptionId = subscriptionId;
        return this;
    }

    public GitLabProjectSubscriptionDeleteInput build() {
        return new GitLabProjectSubscriptionDeleteInput(clientMutationId, subscriptionId);
    }
}
