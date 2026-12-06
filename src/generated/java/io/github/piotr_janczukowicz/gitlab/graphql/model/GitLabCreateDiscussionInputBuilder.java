package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateDiscussionInputBuilder {

    private String clientMutationId;
    private String noteableId;
    private String body;
    private Boolean internal;

    private GitLabCreateDiscussionInputBuilder() {}

    public static GitLabCreateDiscussionInputBuilder builder() {
        return new GitLabCreateDiscussionInputBuilder();
    }

    public static GitLabCreateDiscussionInputBuilder builder(final GitLabCreateDiscussionInput from) {
        return new GitLabCreateDiscussionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .noteableId(from.noteableId())
                .body(from.body())
                .internal(from.internal());
    }

    public GitLabCreateDiscussionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateDiscussionInputBuilder noteableId(final String noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabCreateDiscussionInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabCreateDiscussionInputBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabCreateDiscussionInput build() {
        return new GitLabCreateDiscussionInput(clientMutationId, noteableId, body, internal);
    }
}
