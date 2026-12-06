package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicMoveListInputBuilder {

    private String clientMutationId;
    private String boardId;
    private String epicId;
    private String fromListId;
    private String toListId;
    private String moveBeforeId;
    private String moveAfterId;
    private Integer positionInList;

    private GitLabEpicMoveListInputBuilder() {}

    public static GitLabEpicMoveListInputBuilder builder() {
        return new GitLabEpicMoveListInputBuilder();
    }

    public static GitLabEpicMoveListInputBuilder builder(final GitLabEpicMoveListInput from) {
        return new GitLabEpicMoveListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .boardId(from.boardId())
                .epicId(from.epicId())
                .fromListId(from.fromListId())
                .toListId(from.toListId())
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId())
                .positionInList(from.positionInList());
    }

    public GitLabEpicMoveListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicMoveListInputBuilder boardId(final String boardId) {
        this.boardId = boardId;
        return this;
    }

    public GitLabEpicMoveListInputBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabEpicMoveListInputBuilder fromListId(final String fromListId) {
        this.fromListId = fromListId;
        return this;
    }

    public GitLabEpicMoveListInputBuilder toListId(final String toListId) {
        this.toListId = toListId;
        return this;
    }

    public GitLabEpicMoveListInputBuilder moveBeforeId(final String moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabEpicMoveListInputBuilder moveAfterId(final String moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabEpicMoveListInputBuilder positionInList(final Integer positionInList) {
        this.positionInList = positionInList;
        return this;
    }

    public GitLabEpicMoveListInput build() {
        return new GitLabEpicMoveListInput(clientMutationId, boardId, epicId, fromListId, toListId, moveBeforeId, moveAfterId, positionInList);
    }
}
