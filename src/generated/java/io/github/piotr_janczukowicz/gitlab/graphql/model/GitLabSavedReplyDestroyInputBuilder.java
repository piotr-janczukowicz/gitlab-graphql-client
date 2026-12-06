package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSavedReplyDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabSavedReplyDestroyInputBuilder() {}

    public static GitLabSavedReplyDestroyInputBuilder builder() {
        return new GitLabSavedReplyDestroyInputBuilder();
    }

    public static GitLabSavedReplyDestroyInputBuilder builder(final GitLabSavedReplyDestroyInput from) {
        return new GitLabSavedReplyDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabSavedReplyDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSavedReplyDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSavedReplyDestroyInput build() {
        return new GitLabSavedReplyDestroyInput(clientMutationId, id);
    }
}
