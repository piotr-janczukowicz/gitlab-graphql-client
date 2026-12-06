package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLinkProjectComplianceViolationIssueInputBuilder {

    private String clientMutationId;
    private String violationId;
    private String projectPath;
    private String issueIid;

    private GitLabLinkProjectComplianceViolationIssueInputBuilder() {}

    public static GitLabLinkProjectComplianceViolationIssueInputBuilder builder() {
        return new GitLabLinkProjectComplianceViolationIssueInputBuilder();
    }

    public static GitLabLinkProjectComplianceViolationIssueInputBuilder builder(final GitLabLinkProjectComplianceViolationIssueInput from) {
        return new GitLabLinkProjectComplianceViolationIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .violationId(from.violationId())
                .projectPath(from.projectPath())
                .issueIid(from.issueIid());
    }

    public GitLabLinkProjectComplianceViolationIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLinkProjectComplianceViolationIssueInputBuilder violationId(final String violationId) {
        this.violationId = violationId;
        return this;
    }

    public GitLabLinkProjectComplianceViolationIssueInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabLinkProjectComplianceViolationIssueInputBuilder issueIid(final String issueIid) {
        this.issueIid = issueIid;
        return this;
    }

    public GitLabLinkProjectComplianceViolationIssueInput build() {
        return new GitLabLinkProjectComplianceViolationIssueInput(clientMutationId, violationId, projectPath, issueIid);
    }
}
