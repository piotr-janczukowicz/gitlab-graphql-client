package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClusterAgentTokenRevokeInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabClusterAgentTokenRevokeInputBuilder() {}

    public static GitLabClusterAgentTokenRevokeInputBuilder builder() {
        return new GitLabClusterAgentTokenRevokeInputBuilder();
    }

    public static GitLabClusterAgentTokenRevokeInputBuilder builder(final GitLabClusterAgentTokenRevokeInput from) {
        return new GitLabClusterAgentTokenRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabClusterAgentTokenRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabClusterAgentTokenRevokeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentTokenRevokeInput build() {
        return new GitLabClusterAgentTokenRevokeInput(clientMutationId, id);
    }
}
