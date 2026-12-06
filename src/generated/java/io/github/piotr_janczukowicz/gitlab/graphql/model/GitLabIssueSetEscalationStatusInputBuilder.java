package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueSetEscalationStatusInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private GitLabIssueEscalationStatus status;

    private GitLabIssueSetEscalationStatusInputBuilder() {}

    public static GitLabIssueSetEscalationStatusInputBuilder builder() {
        return new GitLabIssueSetEscalationStatusInputBuilder();
    }

    public static GitLabIssueSetEscalationStatusInputBuilder builder(final GitLabIssueSetEscalationStatusInput from) {
        return new GitLabIssueSetEscalationStatusInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .status(from.status());
    }

    public GitLabIssueSetEscalationStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetEscalationStatusInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetEscalationStatusInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetEscalationStatusInputBuilder status(final GitLabIssueEscalationStatus status) {
        this.status = status;
        return this;
    }

    public GitLabIssueSetEscalationStatusInput build() {
        return new GitLabIssueSetEscalationStatusInput(clientMutationId, projectPath, iid, status);
    }
}
