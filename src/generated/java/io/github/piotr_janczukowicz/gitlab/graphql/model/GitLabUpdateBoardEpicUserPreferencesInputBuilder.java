package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateBoardEpicUserPreferencesInputBuilder {

    private String clientMutationId;
    private String boardId;
    private String epicId;
    private Boolean collapsed;

    private GitLabUpdateBoardEpicUserPreferencesInputBuilder() {}

    public static GitLabUpdateBoardEpicUserPreferencesInputBuilder builder() {
        return new GitLabUpdateBoardEpicUserPreferencesInputBuilder();
    }

    public static GitLabUpdateBoardEpicUserPreferencesInputBuilder builder(final GitLabUpdateBoardEpicUserPreferencesInput from) {
        return new GitLabUpdateBoardEpicUserPreferencesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .boardId(from.boardId())
                .epicId(from.epicId())
                .collapsed(from.collapsed());
    }

    public GitLabUpdateBoardEpicUserPreferencesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateBoardEpicUserPreferencesInputBuilder boardId(final String boardId) {
        this.boardId = boardId;
        return this;
    }

    public GitLabUpdateBoardEpicUserPreferencesInputBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabUpdateBoardEpicUserPreferencesInputBuilder collapsed(final Boolean collapsed) {
        this.collapsed = collapsed;
        return this;
    }

    public GitLabUpdateBoardEpicUserPreferencesInput build() {
        return new GitLabUpdateBoardEpicUserPreferencesInput(clientMutationId, boardId, epicId, collapsed);
    }
}
