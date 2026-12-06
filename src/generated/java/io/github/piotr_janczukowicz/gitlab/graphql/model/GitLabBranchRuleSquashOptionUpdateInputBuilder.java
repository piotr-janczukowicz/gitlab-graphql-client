package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleSquashOptionUpdateInputBuilder {

    private String clientMutationId;
    private String branchRuleId;
    private GitLabSquashOptionSetting squashOption;

    private GitLabBranchRuleSquashOptionUpdateInputBuilder() {}

    public static GitLabBranchRuleSquashOptionUpdateInputBuilder builder() {
        return new GitLabBranchRuleSquashOptionUpdateInputBuilder();
    }

    public static GitLabBranchRuleSquashOptionUpdateInputBuilder builder(final GitLabBranchRuleSquashOptionUpdateInput from) {
        return new GitLabBranchRuleSquashOptionUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .branchRuleId(from.branchRuleId())
                .squashOption(from.squashOption());
    }

    public GitLabBranchRuleSquashOptionUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleSquashOptionUpdateInputBuilder branchRuleId(final String branchRuleId) {
        this.branchRuleId = branchRuleId;
        return this;
    }

    public GitLabBranchRuleSquashOptionUpdateInputBuilder squashOption(final GitLabSquashOptionSetting squashOption) {
        this.squashOption = squashOption;
        return this;
    }

    public GitLabBranchRuleSquashOptionUpdateInput build() {
        return new GitLabBranchRuleSquashOptionUpdateInput(clientMutationId, branchRuleId, squashOption);
    }
}
