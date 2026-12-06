package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicTreeReorderInputBuilder {

    private String clientMutationId;
    private String baseEpicId;
    private GitLabEpicTreeNodeFieldsInputType moved;

    private GitLabEpicTreeReorderInputBuilder() {}

    public static GitLabEpicTreeReorderInputBuilder builder() {
        return new GitLabEpicTreeReorderInputBuilder();
    }

    public static GitLabEpicTreeReorderInputBuilder builder(final GitLabEpicTreeReorderInput from) {
        return new GitLabEpicTreeReorderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .baseEpicId(from.baseEpicId())
                .moved(from.moved());
    }

    public GitLabEpicTreeReorderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEpicTreeReorderInputBuilder baseEpicId(final String baseEpicId) {
        this.baseEpicId = baseEpicId;
        return this;
    }

    public GitLabEpicTreeReorderInputBuilder moved(final GitLabEpicTreeNodeFieldsInputType moved) {
        this.moved = moved;
        return this;
    }

    public GitLabEpicTreeReorderInput build() {
        return new GitLabEpicTreeReorderInput(clientMutationId, baseEpicId, moved);
    }
}
