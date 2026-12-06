package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestSavedViewDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMergeRequestSavedViewDeleteInputBuilder() {}

    public static GitLabMergeRequestSavedViewDeleteInputBuilder builder() {
        return new GitLabMergeRequestSavedViewDeleteInputBuilder();
    }

    public static GitLabMergeRequestSavedViewDeleteInputBuilder builder(final GitLabMergeRequestSavedViewDeleteInput from) {
        return new GitLabMergeRequestSavedViewDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMergeRequestSavedViewDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSavedViewDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestSavedViewDeleteInput build() {
        return new GitLabMergeRequestSavedViewDeleteInput(clientMutationId, id);
    }
}
