package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyBoardInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyBoardInputBuilder() {}

    public static GitLabDestroyBoardInputBuilder builder() {
        return new GitLabDestroyBoardInputBuilder();
    }

    public static GitLabDestroyBoardInputBuilder builder(final GitLabDestroyBoardInput from) {
        return new GitLabDestroyBoardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyBoardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyBoardInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyBoardInput build() {
        return new GitLabDestroyBoardInput(clientMutationId, id);
    }
}
