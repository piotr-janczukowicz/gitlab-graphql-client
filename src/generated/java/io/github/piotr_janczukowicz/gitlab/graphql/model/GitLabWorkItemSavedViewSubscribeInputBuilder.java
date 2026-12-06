package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSavedViewSubscribeInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemSavedViewSubscribeInputBuilder() {}

    public static GitLabWorkItemSavedViewSubscribeInputBuilder builder() {
        return new GitLabWorkItemSavedViewSubscribeInputBuilder();
    }

    public static GitLabWorkItemSavedViewSubscribeInputBuilder builder(final GitLabWorkItemSavedViewSubscribeInput from) {
        return new GitLabWorkItemSavedViewSubscribeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemSavedViewSubscribeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSavedViewSubscribeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemSavedViewSubscribeInput build() {
        return new GitLabWorkItemSavedViewSubscribeInput(clientMutationId, id);
    }
}
