package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteConversationThreadInputBuilder {

    private String clientMutationId;
    private String threadId;

    private GitLabDeleteConversationThreadInputBuilder() {}

    public static GitLabDeleteConversationThreadInputBuilder builder() {
        return new GitLabDeleteConversationThreadInputBuilder();
    }

    public static GitLabDeleteConversationThreadInputBuilder builder(final GitLabDeleteConversationThreadInput from) {
        return new GitLabDeleteConversationThreadInputBuilder()
                .clientMutationId(from.clientMutationId())
                .threadId(from.threadId());
    }

    public GitLabDeleteConversationThreadInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteConversationThreadInputBuilder threadId(final String threadId) {
        this.threadId = threadId;
        return this;
    }

    public GitLabDeleteConversationThreadInput build() {
        return new GitLabDeleteConversationThreadInput(clientMutationId, threadId);
    }
}
