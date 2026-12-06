package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSavedViewUnsubscribeInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemSavedViewUnsubscribeInputBuilder() {}

    public static GitLabWorkItemSavedViewUnsubscribeInputBuilder builder() {
        return new GitLabWorkItemSavedViewUnsubscribeInputBuilder();
    }

    public static GitLabWorkItemSavedViewUnsubscribeInputBuilder builder(final GitLabWorkItemSavedViewUnsubscribeInput from) {
        return new GitLabWorkItemSavedViewUnsubscribeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemSavedViewUnsubscribeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSavedViewUnsubscribeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemSavedViewUnsubscribeInput build() {
        return new GitLabWorkItemSavedViewUnsubscribeInput(clientMutationId, id);
    }
}
