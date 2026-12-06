package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateBoardListInputBuilder {

    private String clientMutationId;
    private Integer position;
    private Boolean collapsed;
    private String listId;

    private GitLabUpdateBoardListInputBuilder() {}

    public static GitLabUpdateBoardListInputBuilder builder() {
        return new GitLabUpdateBoardListInputBuilder();
    }

    public static GitLabUpdateBoardListInputBuilder builder(final GitLabUpdateBoardListInput from) {
        return new GitLabUpdateBoardListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .position(from.position())
                .collapsed(from.collapsed())
                .listId(from.listId());
    }

    public GitLabUpdateBoardListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateBoardListInputBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabUpdateBoardListInputBuilder collapsed(final Boolean collapsed) {
        this.collapsed = collapsed;
        return this;
    }

    public GitLabUpdateBoardListInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitLabUpdateBoardListInput build() {
        return new GitLabUpdateBoardListInput(clientMutationId, position, collapsed, listId);
    }
}
