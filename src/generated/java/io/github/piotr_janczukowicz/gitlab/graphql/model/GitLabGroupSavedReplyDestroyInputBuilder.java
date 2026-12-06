package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSavedReplyDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabGroupSavedReplyDestroyInputBuilder() {}

    public static GitLabGroupSavedReplyDestroyInputBuilder builder() {
        return new GitLabGroupSavedReplyDestroyInputBuilder();
    }

    public static GitLabGroupSavedReplyDestroyInputBuilder builder(final GitLabGroupSavedReplyDestroyInput from) {
        return new GitLabGroupSavedReplyDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabGroupSavedReplyDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSavedReplyDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupSavedReplyDestroyInput build() {
        return new GitLabGroupSavedReplyDestroyInput(clientMutationId, id);
    }
}
