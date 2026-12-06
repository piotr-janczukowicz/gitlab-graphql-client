package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestSetSubscriptionInputBuilder {

    private String clientMutationId;
    private Boolean subscribedState;
    private String projectPath;
    private String iid;

    private GitLabMergeRequestSetSubscriptionInputBuilder() {}

    public static GitLabMergeRequestSetSubscriptionInputBuilder builder() {
        return new GitLabMergeRequestSetSubscriptionInputBuilder();
    }

    public static GitLabMergeRequestSetSubscriptionInputBuilder builder(final GitLabMergeRequestSetSubscriptionInput from) {
        return new GitLabMergeRequestSetSubscriptionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .subscribedState(from.subscribedState())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabMergeRequestSetSubscriptionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSetSubscriptionInputBuilder subscribedState(final Boolean subscribedState) {
        this.subscribedState = subscribedState;
        return this;
    }

    public GitLabMergeRequestSetSubscriptionInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabMergeRequestSetSubscriptionInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestSetSubscriptionInput build() {
        return new GitLabMergeRequestSetSubscriptionInput(clientMutationId, subscribedState, projectPath, iid);
    }
}
