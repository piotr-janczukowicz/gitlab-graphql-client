package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBranchRuleDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabBranchRuleDeleteInputBuilder() {}

    public static GitLabBranchRuleDeleteInputBuilder builder() {
        return new GitLabBranchRuleDeleteInputBuilder();
    }

    public static GitLabBranchRuleDeleteInputBuilder builder(final GitLabBranchRuleDeleteInput from) {
        return new GitLabBranchRuleDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabBranchRuleDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBranchRuleDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBranchRuleDeleteInput build() {
        return new GitLabBranchRuleDeleteInput(clientMutationId, id);
    }
}
