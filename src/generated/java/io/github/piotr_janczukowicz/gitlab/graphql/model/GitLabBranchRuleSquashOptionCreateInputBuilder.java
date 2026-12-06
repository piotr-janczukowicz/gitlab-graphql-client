package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleSquashOptionCreateInputBuilder {

    private String clientMutationId;
    private String branchRuleId;
    private GitLabSquashOptionSetting squashOption;

    private GitLabBranchRuleSquashOptionCreateInputBuilder() {}

    public static GitLabBranchRuleSquashOptionCreateInputBuilder builder() {
        return new GitLabBranchRuleSquashOptionCreateInputBuilder();
    }

    public static GitLabBranchRuleSquashOptionCreateInputBuilder builder(final GitLabBranchRuleSquashOptionCreateInput from) {
        return new GitLabBranchRuleSquashOptionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .branchRuleId(from.branchRuleId())
                .squashOption(from.squashOption());
    }

    public GitLabBranchRuleSquashOptionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleSquashOptionCreateInputBuilder branchRuleId(final String branchRuleId) {
        this.branchRuleId = branchRuleId;
        return this;
    }

    public GitLabBranchRuleSquashOptionCreateInputBuilder squashOption(final GitLabSquashOptionSetting squashOption) {
        this.squashOption = squashOption;
        return this;
    }

    public GitLabBranchRuleSquashOptionCreateInput build() {
        return new GitLabBranchRuleSquashOptionCreateInput(clientMutationId, branchRuleId, squashOption);
    }
}
