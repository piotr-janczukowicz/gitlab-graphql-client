package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSavedViewDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemSavedViewDeleteInputBuilder() {}

    public static GitLabWorkItemSavedViewDeleteInputBuilder builder() {
        return new GitLabWorkItemSavedViewDeleteInputBuilder();
    }

    public static GitLabWorkItemSavedViewDeleteInputBuilder builder(final GitLabWorkItemSavedViewDeleteInput from) {
        return new GitLabWorkItemSavedViewDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemSavedViewDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSavedViewDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemSavedViewDeleteInput build() {
        return new GitLabWorkItemSavedViewDeleteInput(clientMutationId, id);
    }
}
