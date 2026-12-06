package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private GitLabBranchProtectionInput branchProtection;

    private GitLabBranchRuleUpdateInputBuilder() {}

    public static GitLabBranchRuleUpdateInputBuilder builder() {
        return new GitLabBranchRuleUpdateInputBuilder();
    }

    public static GitLabBranchRuleUpdateInputBuilder builder(final GitLabBranchRuleUpdateInput from) {
        return new GitLabBranchRuleUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .branchProtection(from.branchProtection());
    }

    public GitLabBranchRuleUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBranchRuleUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBranchRuleUpdateInputBuilder branchProtection(final GitLabBranchProtectionInput branchProtection) {
        this.branchProtection = branchProtection;
        return this;
    }

    public GitLabBranchRuleUpdateInput build() {
        return new GitLabBranchRuleUpdateInput(clientMutationId, id, name, branchProtection);
    }
}
