package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyCustomEmojiInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyCustomEmojiInputBuilder() {}

    public static GitLabDestroyCustomEmojiInputBuilder builder() {
        return new GitLabDestroyCustomEmojiInputBuilder();
    }

    public static GitLabDestroyCustomEmojiInputBuilder builder(final GitLabDestroyCustomEmojiInput from) {
        return new GitLabDestroyCustomEmojiInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyCustomEmojiInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyCustomEmojiInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyCustomEmojiInput build() {
        return new GitLabDestroyCustomEmojiInput(clientMutationId, id);
    }
}
