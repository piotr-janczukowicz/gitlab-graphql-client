package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardEpicCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String boardId;
    private String listId;
    private String title;

    private GitLabBoardEpicCreateInputBuilder() {}

    public static GitLabBoardEpicCreateInputBuilder builder() {
        return new GitLabBoardEpicCreateInputBuilder();
    }

    public static GitLabBoardEpicCreateInputBuilder builder(final GitLabBoardEpicCreateInput from) {
        return new GitLabBoardEpicCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .boardId(from.boardId())
                .listId(from.listId())
                .title(from.title());
    }

    public GitLabBoardEpicCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBoardEpicCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabBoardEpicCreateInputBuilder boardId(final String boardId) {
        this.boardId = boardId;
        return this;
    }

    public GitLabBoardEpicCreateInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitLabBoardEpicCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabBoardEpicCreateInput build() {
        return new GitLabBoardEpicCreateInput(clientMutationId, groupPath, boardId, listId, title);
    }
}
