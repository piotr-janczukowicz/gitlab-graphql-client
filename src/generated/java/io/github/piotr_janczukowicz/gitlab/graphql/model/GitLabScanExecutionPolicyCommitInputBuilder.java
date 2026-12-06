package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabScanExecutionPolicyCommitInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String projectPath;
    private String policyYaml;
    private GitLabMutationOperationMode operationMode;
    private String name;

    private GitLabScanExecutionPolicyCommitInputBuilder() {}

    public static GitLabScanExecutionPolicyCommitInputBuilder builder() {
        return new GitLabScanExecutionPolicyCommitInputBuilder();
    }

    public static GitLabScanExecutionPolicyCommitInputBuilder builder(final GitLabScanExecutionPolicyCommitInput from) {
        return new GitLabScanExecutionPolicyCommitInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .projectPath(from.projectPath())
                .policyYaml(from.policyYaml())
                .operationMode(from.operationMode())
                .name(from.name());
    }

    public GitLabScanExecutionPolicyCommitInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabScanExecutionPolicyCommitInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabScanExecutionPolicyCommitInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabScanExecutionPolicyCommitInputBuilder policyYaml(final String policyYaml) {
        this.policyYaml = policyYaml;
        return this;
    }

    public GitLabScanExecutionPolicyCommitInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabScanExecutionPolicyCommitInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabScanExecutionPolicyCommitInput build() {
        return new GitLabScanExecutionPolicyCommitInput(clientMutationId, fullPath, projectPath, policyYaml, operationMode, name);
    }
}
