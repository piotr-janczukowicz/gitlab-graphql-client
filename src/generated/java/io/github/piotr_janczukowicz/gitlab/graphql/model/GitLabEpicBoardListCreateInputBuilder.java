package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicBoardListCreateInputBuilder {

    private String clientMutationId;
    private Boolean backlog;
    private String labelId;
    private String boardId;

    private GitLabEpicBoardListCreateInputBuilder() {}

    public static GitLabEpicBoardListCreateInputBuilder builder() {
        return new GitLabEpicBoardListCreateInputBuilder();
    }

    public static GitLabEpicBoardListCreateInputBuilder builder(final GitLabEpicBoardListCreateInput from) {
        return new GitLabEpicBoardListCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .backlog(from.backlog())
                .labelId(from.labelId())
                .boardId(from.boardId());
    }

    public GitLabEpicBoardListCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicBoardListCreateInputBuilder backlog(final Boolean backlog) {
        this.backlog = backlog;
        return this;
    }

    public GitLabEpicBoardListCreateInputBuilder labelId(final String labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabEpicBoardListCreateInputBuilder boardId(final String boardId) {
        this.boardId = boardId;
        return this;
    }

    public GitLabEpicBoardListCreateInput build() {
        return new GitLabEpicBoardListCreateInput(clientMutationId, backlog, labelId, boardId);
    }
}
