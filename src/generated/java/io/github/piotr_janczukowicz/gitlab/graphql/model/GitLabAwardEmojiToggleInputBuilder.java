package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAwardEmojiToggleInputBuilder {

    private String clientMutationId;
    private String awardableId;
    private String name;

    private GitLabAwardEmojiToggleInputBuilder() {}

    public static GitLabAwardEmojiToggleInputBuilder builder() {
        return new GitLabAwardEmojiToggleInputBuilder();
    }

    public static GitLabAwardEmojiToggleInputBuilder builder(final GitLabAwardEmojiToggleInput from) {
        return new GitLabAwardEmojiToggleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .awardableId(from.awardableId())
                .name(from.name());
    }

    public GitLabAwardEmojiToggleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAwardEmojiToggleInputBuilder awardableId(final String awardableId) {
        this.awardableId = awardableId;
        return this;
    }

    public GitLabAwardEmojiToggleInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAwardEmojiToggleInput build() {
        return new GitLabAwardEmojiToggleInput(clientMutationId, awardableId, name);
    }
}
