package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicSetSubscriptionInputBuilder {

    private String clientMutationId;
    private String iid;
    private String groupPath;
    private Boolean subscribedState;

    private GitLabEpicSetSubscriptionInputBuilder() {}

    public static GitLabEpicSetSubscriptionInputBuilder builder() {
        return new GitLabEpicSetSubscriptionInputBuilder();
    }

    public static GitLabEpicSetSubscriptionInputBuilder builder(final GitLabEpicSetSubscriptionInput from) {
        return new GitLabEpicSetSubscriptionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .iid(from.iid())
                .groupPath(from.groupPath())
                .subscribedState(from.subscribedState());
    }

    public GitLabEpicSetSubscriptionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicSetSubscriptionInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabEpicSetSubscriptionInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabEpicSetSubscriptionInputBuilder subscribedState(final Boolean subscribedState) {
        this.subscribedState = subscribedState;
        return this;
    }

    public GitLabEpicSetSubscriptionInput build() {
        return new GitLabEpicSetSubscriptionInput(clientMutationId, iid, groupPath, subscribedState);
    }
}
