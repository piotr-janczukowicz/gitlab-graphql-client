package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueSetSeverityInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private GitLabIssuableSeverity severity;

    private GitLabIssueSetSeverityInputBuilder() {}

    public static GitLabIssueSetSeverityInputBuilder builder() {
        return new GitLabIssueSetSeverityInputBuilder();
    }

    public static GitLabIssueSetSeverityInputBuilder builder(final GitLabIssueSetSeverityInput from) {
        return new GitLabIssueSetSeverityInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .severity(from.severity());
    }

    public GitLabIssueSetSeverityInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetSeverityInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetSeverityInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetSeverityInputBuilder severity(final GitLabIssuableSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabIssueSetSeverityInput build() {
        return new GitLabIssueSetSeverityInput(clientMutationId, projectPath, iid, severity);
    }
}
