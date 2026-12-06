package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;

    private GitLabBranchRuleCreateInputBuilder() {}

    public static GitLabBranchRuleCreateInputBuilder builder() {
        return new GitLabBranchRuleCreateInputBuilder();
    }

    public static GitLabBranchRuleCreateInputBuilder builder(final GitLabBranchRuleCreateInput from) {
        return new GitLabBranchRuleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name());
    }

    public GitLabBranchRuleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabBranchRuleCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBranchRuleCreateInput build() {
        return new GitLabBranchRuleCreateInput(clientMutationId, projectPath, name);
    }
}
