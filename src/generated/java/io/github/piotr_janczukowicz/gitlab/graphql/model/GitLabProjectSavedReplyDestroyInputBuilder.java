package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSavedReplyDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabProjectSavedReplyDestroyInputBuilder() {}

    public static GitLabProjectSavedReplyDestroyInputBuilder builder() {
        return new GitLabProjectSavedReplyDestroyInputBuilder();
    }

    public static GitLabProjectSavedReplyDestroyInputBuilder builder(final GitLabProjectSavedReplyDestroyInput from) {
        return new GitLabProjectSavedReplyDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabProjectSavedReplyDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSavedReplyDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectSavedReplyDestroyInput build() {
        return new GitLabProjectSavedReplyDestroyInput(clientMutationId, id);
    }
}
