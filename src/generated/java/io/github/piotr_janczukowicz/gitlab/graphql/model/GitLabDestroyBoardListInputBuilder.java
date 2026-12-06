package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyBoardListInputBuilder {

    private String clientMutationId;
    private String listId;

    private GitLabDestroyBoardListInputBuilder() {}

    public static GitLabDestroyBoardListInputBuilder builder() {
        return new GitLabDestroyBoardListInputBuilder();
    }

    public static GitLabDestroyBoardListInputBuilder builder(final GitLabDestroyBoardListInput from) {
        return new GitLabDestroyBoardListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .listId(from.listId());
    }

    public GitLabDestroyBoardListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyBoardListInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitLabDestroyBoardListInput build() {
        return new GitLabDestroyBoardListInput(clientMutationId, listId);
    }
}
