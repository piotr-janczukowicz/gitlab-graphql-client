package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyEpicBoardInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyEpicBoardInputBuilder() {}

    public static GitLabDestroyEpicBoardInputBuilder builder() {
        return new GitLabDestroyEpicBoardInputBuilder();
    }

    public static GitLabDestroyEpicBoardInputBuilder builder(final GitLabDestroyEpicBoardInput from) {
        return new GitLabDestroyEpicBoardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyEpicBoardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyEpicBoardInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyEpicBoardInput build() {
        return new GitLabDestroyEpicBoardInput(clientMutationId, id);
    }
}
