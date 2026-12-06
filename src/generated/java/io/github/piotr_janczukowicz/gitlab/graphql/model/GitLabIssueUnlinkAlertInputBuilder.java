package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueUnlinkAlertInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private String alertId;

    private GitLabIssueUnlinkAlertInputBuilder() {}

    public static GitLabIssueUnlinkAlertInputBuilder builder() {
        return new GitLabIssueUnlinkAlertInputBuilder();
    }

    public static GitLabIssueUnlinkAlertInputBuilder builder(final GitLabIssueUnlinkAlertInput from) {
        return new GitLabIssueUnlinkAlertInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .alertId(from.alertId());
    }

    public GitLabIssueUnlinkAlertInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueUnlinkAlertInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueUnlinkAlertInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueUnlinkAlertInputBuilder alertId(final String alertId) {
        this.alertId = alertId;
        return this;
    }

    public GitLabIssueUnlinkAlertInput build() {
        return new GitLabIssueUnlinkAlertInput(clientMutationId, projectPath, iid, alertId);
    }
}
