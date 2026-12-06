package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateEpicBoardListInputBuilder {

    private String clientMutationId;
    private Integer position;
    private Boolean collapsed;
    private String listId;

    private GitLabUpdateEpicBoardListInputBuilder() {}

    public static GitLabUpdateEpicBoardListInputBuilder builder() {
        return new GitLabUpdateEpicBoardListInputBuilder();
    }

    public static GitLabUpdateEpicBoardListInputBuilder builder(final GitLabUpdateEpicBoardListInput from) {
        return new GitLabUpdateEpicBoardListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .position(from.position())
                .collapsed(from.collapsed())
                .listId(from.listId());
    }

    public GitLabUpdateEpicBoardListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateEpicBoardListInputBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabUpdateEpicBoardListInputBuilder collapsed(final Boolean collapsed) {
        this.collapsed = collapsed;
        return this;
    }

    public GitLabUpdateEpicBoardListInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitLabUpdateEpicBoardListInput build() {
        return new GitLabUpdateEpicBoardListInput(clientMutationId, position, collapsed, listId);
    }
}
