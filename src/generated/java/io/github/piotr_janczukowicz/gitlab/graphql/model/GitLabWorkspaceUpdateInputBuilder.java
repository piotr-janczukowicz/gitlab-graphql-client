package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkspaceUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String desiredState;

    private GitLabWorkspaceUpdateInputBuilder() {}

    public static GitLabWorkspaceUpdateInputBuilder builder() {
        return new GitLabWorkspaceUpdateInputBuilder();
    }

    public static GitLabWorkspaceUpdateInputBuilder builder(final GitLabWorkspaceUpdateInput from) {
        return new GitLabWorkspaceUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .desiredState(from.desiredState());
    }

    public GitLabWorkspaceUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkspaceUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkspaceUpdateInputBuilder desiredState(final String desiredState) {
        this.desiredState = desiredState;
        return this;
    }

    public GitLabWorkspaceUpdateInput build() {
        return new GitLabWorkspaceUpdateInput(clientMutationId, id, desiredState);
    }
}
