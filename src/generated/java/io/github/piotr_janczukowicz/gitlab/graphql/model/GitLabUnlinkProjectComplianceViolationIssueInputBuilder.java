package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUnlinkProjectComplianceViolationIssueInputBuilder {

    private String clientMutationId;
    private String violationId;
    private String projectPath;
    private String issueIid;

    private GitLabUnlinkProjectComplianceViolationIssueInputBuilder() {}

    public static GitLabUnlinkProjectComplianceViolationIssueInputBuilder builder() {
        return new GitLabUnlinkProjectComplianceViolationIssueInputBuilder();
    }

    public static GitLabUnlinkProjectComplianceViolationIssueInputBuilder builder(final GitLabUnlinkProjectComplianceViolationIssueInput from) {
        return new GitLabUnlinkProjectComplianceViolationIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .violationId(from.violationId())
                .projectPath(from.projectPath())
                .issueIid(from.issueIid());
    }

    public GitLabUnlinkProjectComplianceViolationIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUnlinkProjectComplianceViolationIssueInputBuilder violationId(final String violationId) {
        this.violationId = violationId;
        return this;
    }

    public GitLabUnlinkProjectComplianceViolationIssueInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUnlinkProjectComplianceViolationIssueInputBuilder issueIid(final String issueIid) {
        this.issueIid = issueIid;
        return this;
    }

    public GitLabUnlinkProjectComplianceViolationIssueInput build() {
        return new GitLabUnlinkProjectComplianceViolationIssueInput(clientMutationId, violationId, projectPath, issueIid);
    }
}
