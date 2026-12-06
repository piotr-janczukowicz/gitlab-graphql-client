package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateCustomEmojiInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String name;
    private String url;

    private GitLabCreateCustomEmojiInputBuilder() {}

    public static GitLabCreateCustomEmojiInputBuilder builder() {
        return new GitLabCreateCustomEmojiInputBuilder();
    }

    public static GitLabCreateCustomEmojiInputBuilder builder(final GitLabCreateCustomEmojiInput from) {
        return new GitLabCreateCustomEmojiInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .name(from.name())
                .url(from.url());
    }

    public GitLabCreateCustomEmojiInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateCustomEmojiInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabCreateCustomEmojiInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCreateCustomEmojiInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabCreateCustomEmojiInput build() {
        return new GitLabCreateCustomEmojiInput(clientMutationId, groupPath, name, url);
    }
}
