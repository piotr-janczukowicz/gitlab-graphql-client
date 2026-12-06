package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateNoteInputBuilder {

    private String clientMutationId;
    private String noteableId;
    private String body;
    private Boolean internal;
    private String discussionId;
    private String mergeRequestDiffHeadSha;

    private GitLabCreateNoteInputBuilder() {}

    public static GitLabCreateNoteInputBuilder builder() {
        return new GitLabCreateNoteInputBuilder();
    }

    public static GitLabCreateNoteInputBuilder builder(final GitLabCreateNoteInput from) {
        return new GitLabCreateNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .noteableId(from.noteableId())
                .body(from.body())
                .internal(from.internal())
                .discussionId(from.discussionId())
                .mergeRequestDiffHeadSha(from.mergeRequestDiffHeadSha());
    }

    public GitLabCreateNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateNoteInputBuilder noteableId(final String noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabCreateNoteInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabCreateNoteInputBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabCreateNoteInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitLabCreateNoteInputBuilder mergeRequestDiffHeadSha(final String mergeRequestDiffHeadSha) {
        this.mergeRequestDiffHeadSha = mergeRequestDiffHeadSha;
        return this;
    }

    public GitLabCreateNoteInput build() {
        return new GitLabCreateNoteInput(clientMutationId, noteableId, body, internal, discussionId, mergeRequestDiffHeadSha);
    }
}
