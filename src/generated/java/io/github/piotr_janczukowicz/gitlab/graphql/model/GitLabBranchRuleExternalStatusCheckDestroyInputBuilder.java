package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleExternalStatusCheckDestroyInputBuilder {

    private String clientMutationId;
    private String id;
    private String branchRuleId;

    private GitLabBranchRuleExternalStatusCheckDestroyInputBuilder() {}

    public static GitLabBranchRuleExternalStatusCheckDestroyInputBuilder builder() {
        return new GitLabBranchRuleExternalStatusCheckDestroyInputBuilder();
    }

    public static GitLabBranchRuleExternalStatusCheckDestroyInputBuilder builder(final GitLabBranchRuleExternalStatusCheckDestroyInput from) {
        return new GitLabBranchRuleExternalStatusCheckDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .branchRuleId(from.branchRuleId());
    }

    public GitLabBranchRuleExternalStatusCheckDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckDestroyInputBuilder branchRuleId(final String branchRuleId) {
        this.branchRuleId = branchRuleId;
        return this;
    }

    public GitLabBranchRuleExternalStatusCheckDestroyInput build() {
        return new GitLabBranchRuleExternalStatusCheckDestroyInput(clientMutationId, id, branchRuleId);
    }
}
