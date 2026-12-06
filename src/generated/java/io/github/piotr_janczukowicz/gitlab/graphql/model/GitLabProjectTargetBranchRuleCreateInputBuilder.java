package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTargetBranchRuleCreateInputBuilder {

    private String clientMutationId;
    private String projectId;
    private String name;
    private String targetBranch;

    private GitLabProjectTargetBranchRuleCreateInputBuilder() {}

    public static GitLabProjectTargetBranchRuleCreateInputBuilder builder() {
        return new GitLabProjectTargetBranchRuleCreateInputBuilder();
    }

    public static GitLabProjectTargetBranchRuleCreateInputBuilder builder(final GitLabProjectTargetBranchRuleCreateInput from) {
        return new GitLabProjectTargetBranchRuleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .name(from.name())
                .targetBranch(from.targetBranch());
    }

    public GitLabProjectTargetBranchRuleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectTargetBranchRuleCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectTargetBranchRuleCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectTargetBranchRuleCreateInputBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectTargetBranchRuleCreateInput build() {
        return new GitLabProjectTargetBranchRuleCreateInput(clientMutationId, projectId, name, targetBranch);
    }
}
