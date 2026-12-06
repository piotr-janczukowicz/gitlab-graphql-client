package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateDiffNoteInputBuilder {

    private String clientMutationId;
    private String noteableId;
    private String body;
    private Boolean internal;
    private GitLabDiffPositionInput position;

    private GitLabCreateDiffNoteInputBuilder() {}

    public static GitLabCreateDiffNoteInputBuilder builder() {
        return new GitLabCreateDiffNoteInputBuilder();
    }

    public static GitLabCreateDiffNoteInputBuilder builder(final GitLabCreateDiffNoteInput from) {
        return new GitLabCreateDiffNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .noteableId(from.noteableId())
                .body(from.body())
                .internal(from.internal())
                .position(from.position());
    }

    public GitLabCreateDiffNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateDiffNoteInputBuilder noteableId(final String noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabCreateDiffNoteInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabCreateDiffNoteInputBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabCreateDiffNoteInputBuilder position(final GitLabDiffPositionInput position) {
        this.position = position;
        return this;
    }

    public GitLabCreateDiffNoteInput build() {
        return new GitLabCreateDiffNoteInput(clientMutationId, noteableId, body, internal, position);
    }
}
