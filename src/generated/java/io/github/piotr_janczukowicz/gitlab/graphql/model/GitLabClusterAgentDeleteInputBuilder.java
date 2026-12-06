package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClusterAgentDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabClusterAgentDeleteInputBuilder() {}

    public static GitLabClusterAgentDeleteInputBuilder builder() {
        return new GitLabClusterAgentDeleteInputBuilder();
    }

    public static GitLabClusterAgentDeleteInputBuilder builder(final GitLabClusterAgentDeleteInput from) {
        return new GitLabClusterAgentDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabClusterAgentDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabClusterAgentDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentDeleteInput build() {
        return new GitLabClusterAgentDeleteInput(clientMutationId, id);
    }
}
