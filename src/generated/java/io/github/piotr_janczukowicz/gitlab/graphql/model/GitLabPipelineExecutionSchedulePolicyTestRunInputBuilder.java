package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder {

    private String clientMutationId;
    private String policyId;
    private String projectPath;

    private GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder() {}

    public static GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder builder() {
        return new GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder();
    }

    public static GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder builder(final GitLabPipelineExecutionSchedulePolicyTestRunInput from) {
        return new GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder()
                .clientMutationId(from.clientMutationId())
                .policyId(from.policyId())
                .projectPath(from.projectPath());
    }

    public GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder policyId(final String policyId) {
        this.policyId = policyId;
        return this;
    }

    public GitLabPipelineExecutionSchedulePolicyTestRunInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPipelineExecutionSchedulePolicyTestRunInput build() {
        return new GitLabPipelineExecutionSchedulePolicyTestRunInput(clientMutationId, policyId, projectPath);
    }
}
