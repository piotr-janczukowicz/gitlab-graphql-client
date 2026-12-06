package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTargetBranchRuleDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabProjectTargetBranchRuleDestroyInputBuilder() {}

    public static GitLabProjectTargetBranchRuleDestroyInputBuilder builder() {
        return new GitLabProjectTargetBranchRuleDestroyInputBuilder();
    }

    public static GitLabProjectTargetBranchRuleDestroyInputBuilder builder(final GitLabProjectTargetBranchRuleDestroyInput from) {
        return new GitLabProjectTargetBranchRuleDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabProjectTargetBranchRuleDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectTargetBranchRuleDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectTargetBranchRuleDestroyInput build() {
        return new GitLabProjectTargetBranchRuleDestroyInput(clientMutationId, id);
    }
}
