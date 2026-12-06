package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabIssueMoveListInputBuilder {

    private String clientMutationId;
    private String boardId;
    private String projectPath;
    private String iid;
    private String fromListId;
    private String toListId;
    private String moveBeforeId;
    private String moveAfterId;
    private Integer positionInList;
    private OptionalNull<String> epicId;

    private GitLabIssueMoveListInputBuilder() {}

    public static GitLabIssueMoveListInputBuilder builder() {
        return new GitLabIssueMoveListInputBuilder();
    }

    public static GitLabIssueMoveListInputBuilder builder(final GitLabIssueMoveListInput from) {
        return new GitLabIssueMoveListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .boardId(from.boardId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .fromListId(from.fromListId())
                .toListId(from.toListId())
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId())
                .positionInList(from.positionInList())
                .epicId(from.epicId());
    }

    public GitLabIssueMoveListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueMoveListInputBuilder boardId(final String boardId) {
        this.boardId = boardId;
        return this;
    }

    public GitLabIssueMoveListInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueMoveListInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueMoveListInputBuilder fromListId(final String fromListId) {
        this.fromListId = fromListId;
        return this;
    }

    public GitLabIssueMoveListInputBuilder toListId(final String toListId) {
        this.toListId = toListId;
        return this;
    }

    public GitLabIssueMoveListInputBuilder moveBeforeId(final String moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabIssueMoveListInputBuilder moveAfterId(final String moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabIssueMoveListInputBuilder positionInList(final Integer positionInList) {
        this.positionInList = positionInList;
        return this;
    }

    public GitLabIssueMoveListInputBuilder epicId(final OptionalNull<String> epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabIssueMoveListInput build() {
        return new GitLabIssueMoveListInput(clientMutationId, boardId, projectPath, iid, fromListId, toListId, moveBeforeId, moveAfterId, positionInList, epicId);
    }
}
