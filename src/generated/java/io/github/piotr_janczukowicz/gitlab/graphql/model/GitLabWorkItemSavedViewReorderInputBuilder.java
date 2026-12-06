package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSavedViewReorderInputBuilder {

    private String clientMutationId;
    private String id;
    private String moveBeforeId;
    private String moveAfterId;

    private GitLabWorkItemSavedViewReorderInputBuilder() {}

    public static GitLabWorkItemSavedViewReorderInputBuilder builder() {
        return new GitLabWorkItemSavedViewReorderInputBuilder();
    }

    public static GitLabWorkItemSavedViewReorderInputBuilder builder(final GitLabWorkItemSavedViewReorderInput from) {
        return new GitLabWorkItemSavedViewReorderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId());
    }

    public GitLabWorkItemSavedViewReorderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSavedViewReorderInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemSavedViewReorderInputBuilder moveBeforeId(final String moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabWorkItemSavedViewReorderInputBuilder moveAfterId(final String moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabWorkItemSavedViewReorderInput build() {
        return new GitLabWorkItemSavedViewReorderInput(clientMutationId, id, moveBeforeId, moveAfterId);
    }
}
