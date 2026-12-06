package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder {

    private String clientMutationId;
    private String workflowId;
    private String toolName;
    private GitLabJson toolCallArgs;
    private String pattern;
    private GitLabDuoWorkflowToolCallApprovalSource approvalSource;

    private GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder() {}

    public static GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder builder() {
        return new GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder();
    }

    public static GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder builder(final GitLabUpdateDuoWorkflowToolCallApprovalsInput from) {
        return new GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .workflowId(from.workflowId())
                .toolName(from.toolName())
                .toolCallArgs(from.toolCallArgs())
                .pattern(from.pattern())
                .approvalSource(from.approvalSource());
    }

    public GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder workflowId(final String workflowId) {
        this.workflowId = workflowId;
        return this;
    }

    public GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder toolCallArgs(final GitLabJson toolCallArgs) {
        this.toolCallArgs = toolCallArgs;
        return this;
    }

    public GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitLabUpdateDuoWorkflowToolCallApprovalsInputBuilder approvalSource(final GitLabDuoWorkflowToolCallApprovalSource approvalSource) {
        this.approvalSource = approvalSource;
        return this;
    }

    public GitLabUpdateDuoWorkflowToolCallApprovalsInput build() {
        return new GitLabUpdateDuoWorkflowToolCallApprovalsInput(clientMutationId, workflowId, toolName, toolCallArgs, pattern, approvalSource);
    }
}
