package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateImageDiffNoteInputBuilder {

    private String clientMutationId;
    private String noteableId;
    private String body;
    private Boolean internal;
    private GitLabDiffImagePositionInput position;

    private GitLabCreateImageDiffNoteInputBuilder() {}

    public static GitLabCreateImageDiffNoteInputBuilder builder() {
        return new GitLabCreateImageDiffNoteInputBuilder();
    }

    public static GitLabCreateImageDiffNoteInputBuilder builder(final GitLabCreateImageDiffNoteInput from) {
        return new GitLabCreateImageDiffNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .noteableId(from.noteableId())
                .body(from.body())
                .internal(from.internal())
                .position(from.position());
    }

    public GitLabCreateImageDiffNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateImageDiffNoteInputBuilder noteableId(final String noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabCreateImageDiffNoteInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabCreateImageDiffNoteInputBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabCreateImageDiffNoteInputBuilder position(final GitLabDiffImagePositionInput position) {
        this.position = position;
        return this;
    }

    public GitLabCreateImageDiffNoteInput build() {
        return new GitLabCreateImageDiffNoteInput(clientMutationId, noteableId, body, internal, position);
    }
}
