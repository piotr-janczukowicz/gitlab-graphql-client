package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsReorderInputBuilder {

    private String clientMutationId;
    private String id;
    private String moveBeforeId;
    private String moveAfterId;

    private GitLabWorkItemsReorderInputBuilder() {}

    public static GitLabWorkItemsReorderInputBuilder builder() {
        return new GitLabWorkItemsReorderInputBuilder();
    }

    public static GitLabWorkItemsReorderInputBuilder builder(final GitLabWorkItemsReorderInput from) {
        return new GitLabWorkItemsReorderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId());
    }

    public GitLabWorkItemsReorderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemsReorderInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsReorderInputBuilder moveBeforeId(final String moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabWorkItemsReorderInputBuilder moveAfterId(final String moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabWorkItemsReorderInput build() {
        return new GitLabWorkItemsReorderInput(clientMutationId, id, moveBeforeId, moveAfterId);
    }
}
