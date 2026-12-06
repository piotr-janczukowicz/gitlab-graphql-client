package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueSetSubscriptionInputBuilder {

    private String clientMutationId;
    private Boolean subscribedState;
    private String projectPath;
    private String iid;

    private GitLabIssueSetSubscriptionInputBuilder() {}

    public static GitLabIssueSetSubscriptionInputBuilder builder() {
        return new GitLabIssueSetSubscriptionInputBuilder();
    }

    public static GitLabIssueSetSubscriptionInputBuilder builder(final GitLabIssueSetSubscriptionInput from) {
        return new GitLabIssueSetSubscriptionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .subscribedState(from.subscribedState())
                .projectPath(from.projectPath())
                .iid(from.iid());
    }

    public GitLabIssueSetSubscriptionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetSubscriptionInputBuilder subscribedState(final Boolean subscribedState) {
        this.subscribedState = subscribedState;
        return this;
    }

    public GitLabIssueSetSubscriptionInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetSubscriptionInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetSubscriptionInput build() {
        return new GitLabIssueSetSubscriptionInput(clientMutationId, subscribedState, projectPath, iid);
    }
}
