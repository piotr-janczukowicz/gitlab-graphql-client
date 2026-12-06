package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardListCreateInputBuilder {

    private String clientMutationId;
    private Boolean backlog;
    private String labelId;
    private String boardId;
    private Integer position;
    private String milestoneId;
    private String iterationId;
    private String assigneeId;
    private String statusId;

    private GitLabBoardListCreateInputBuilder() {}

    public static GitLabBoardListCreateInputBuilder builder() {
        return new GitLabBoardListCreateInputBuilder();
    }

    public static GitLabBoardListCreateInputBuilder builder(final GitLabBoardListCreateInput from) {
        return new GitLabBoardListCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .backlog(from.backlog())
                .labelId(from.labelId())
                .boardId(from.boardId())
                .position(from.position())
                .milestoneId(from.milestoneId())
                .iterationId(from.iterationId())
                .assigneeId(from.assigneeId())
                .statusId(from.statusId());
    }

    public GitLabBoardListCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBoardListCreateInputBuilder backlog(final Boolean backlog) {
        this.backlog = backlog;
        return this;
    }

    public GitLabBoardListCreateInputBuilder labelId(final String labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabBoardListCreateInputBuilder boardId(final String boardId) {
        this.boardId = boardId;
        return this;
    }

    public GitLabBoardListCreateInputBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabBoardListCreateInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabBoardListCreateInputBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabBoardListCreateInputBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabBoardListCreateInputBuilder statusId(final String statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabBoardListCreateInput build() {
        return new GitLabBoardListCreateInput(clientMutationId, backlog, labelId, boardId, position, milestoneId, iterationId, assigneeId, statusId);
    }
}
