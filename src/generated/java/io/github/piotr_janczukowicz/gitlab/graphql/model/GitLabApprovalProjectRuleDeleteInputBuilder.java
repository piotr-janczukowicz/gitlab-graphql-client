package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApprovalProjectRuleDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabApprovalProjectRuleDeleteInputBuilder() {}

    public static GitLabApprovalProjectRuleDeleteInputBuilder builder() {
        return new GitLabApprovalProjectRuleDeleteInputBuilder();
    }

    public static GitLabApprovalProjectRuleDeleteInputBuilder builder(final GitLabApprovalProjectRuleDeleteInput from) {
        return new GitLabApprovalProjectRuleDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabApprovalProjectRuleDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabApprovalProjectRuleDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabApprovalProjectRuleDeleteInput build() {
        return new GitLabApprovalProjectRuleDeleteInput(clientMutationId, id);
    }
}
