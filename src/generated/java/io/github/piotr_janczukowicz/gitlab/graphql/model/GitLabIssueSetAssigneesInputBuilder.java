package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabIssueSetAssigneesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> assigneeUsernames;
    private GitLabMutationOperationMode operationMode;

    private GitLabIssueSetAssigneesInputBuilder() {}

    public static GitLabIssueSetAssigneesInputBuilder builder() {
        return new GitLabIssueSetAssigneesInputBuilder();
    }

    public static GitLabIssueSetAssigneesInputBuilder builder(final GitLabIssueSetAssigneesInput from) {
        return new GitLabIssueSetAssigneesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .assigneeUsernames(from.assigneeUsernames())
                .operationMode(from.operationMode());
    }

    public GitLabIssueSetAssigneesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetAssigneesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetAssigneesInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetAssigneesInputBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabIssueSetAssigneesInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabIssueSetAssigneesInput build() {
        return new GitLabIssueSetAssigneesInput(clientMutationId, projectPath, iid, assigneeUsernames, operationMode);
    }
}
