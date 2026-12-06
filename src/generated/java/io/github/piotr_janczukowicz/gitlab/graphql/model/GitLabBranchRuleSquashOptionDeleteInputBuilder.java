package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleSquashOptionDeleteInputBuilder {

    private String clientMutationId;
    private String branchRuleId;

    private GitLabBranchRuleSquashOptionDeleteInputBuilder() {}

    public static GitLabBranchRuleSquashOptionDeleteInputBuilder builder() {
        return new GitLabBranchRuleSquashOptionDeleteInputBuilder();
    }

    public static GitLabBranchRuleSquashOptionDeleteInputBuilder builder(final GitLabBranchRuleSquashOptionDeleteInput from) {
        return new GitLabBranchRuleSquashOptionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .branchRuleId(from.branchRuleId());
    }

    public GitLabBranchRuleSquashOptionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleSquashOptionDeleteInputBuilder branchRuleId(final String branchRuleId) {
        this.branchRuleId = branchRuleId;
        return this;
    }

    public GitLabBranchRuleSquashOptionDeleteInput build() {
        return new GitLabBranchRuleSquashOptionDeleteInput(clientMutationId, branchRuleId);
    }
}
