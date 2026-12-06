package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicBoardListDestroyInputBuilder {

    private String clientMutationId;
    private String listId;

    private GitLabEpicBoardListDestroyInputBuilder() {}

    public static GitLabEpicBoardListDestroyInputBuilder builder() {
        return new GitLabEpicBoardListDestroyInputBuilder();
    }

    public static GitLabEpicBoardListDestroyInputBuilder builder(final GitLabEpicBoardListDestroyInput from) {
        return new GitLabEpicBoardListDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .listId(from.listId());
    }

    public GitLabEpicBoardListDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicBoardListDestroyInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitLabEpicBoardListDestroyInput build() {
        return new GitLabEpicBoardListDestroyInput(clientMutationId, listId);
    }
}
