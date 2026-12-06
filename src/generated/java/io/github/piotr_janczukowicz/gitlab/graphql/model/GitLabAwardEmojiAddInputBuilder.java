package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAwardEmojiAddInputBuilder {

    private String clientMutationId;
    private String awardableId;
    private String name;

    private GitLabAwardEmojiAddInputBuilder() {}

    public static GitLabAwardEmojiAddInputBuilder builder() {
        return new GitLabAwardEmojiAddInputBuilder();
    }

    public static GitLabAwardEmojiAddInputBuilder builder(final GitLabAwardEmojiAddInput from) {
        return new GitLabAwardEmojiAddInputBuilder()
                .clientMutationId(from.clientMutationId())
                .awardableId(from.awardableId())
                .name(from.name());
    }

    public GitLabAwardEmojiAddInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAwardEmojiAddInputBuilder awardableId(final String awardableId) {
        this.awardableId = awardableId;
        return this;
    }

    public GitLabAwardEmojiAddInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAwardEmojiAddInput build() {
        return new GitLabAwardEmojiAddInput(clientMutationId, awardableId, name);
    }
}
