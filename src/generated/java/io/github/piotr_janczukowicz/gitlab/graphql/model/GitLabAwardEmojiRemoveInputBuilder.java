package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAwardEmojiRemoveInputBuilder {

    private String clientMutationId;
    private String awardableId;
    private String name;

    private GitLabAwardEmojiRemoveInputBuilder() {}

    public static GitLabAwardEmojiRemoveInputBuilder builder() {
        return new GitLabAwardEmojiRemoveInputBuilder();
    }

    public static GitLabAwardEmojiRemoveInputBuilder builder(final GitLabAwardEmojiRemoveInput from) {
        return new GitLabAwardEmojiRemoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .awardableId(from.awardableId())
                .name(from.name());
    }

    public GitLabAwardEmojiRemoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAwardEmojiRemoveInputBuilder awardableId(final String awardableId) {
        this.awardableId = awardableId;
        return this;
    }

    public GitLabAwardEmojiRemoveInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAwardEmojiRemoveInput build() {
        return new GitLabAwardEmojiRemoveInput(clientMutationId, awardableId, name);
    }
}
