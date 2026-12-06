package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTimelineEventPromoteFromNoteInputBuilder {

    private String clientMutationId;
    private String noteId;

    private GitLabTimelineEventPromoteFromNoteInputBuilder() {}

    public static GitLabTimelineEventPromoteFromNoteInputBuilder builder() {
        return new GitLabTimelineEventPromoteFromNoteInputBuilder();
    }

    public static GitLabTimelineEventPromoteFromNoteInputBuilder builder(final GitLabTimelineEventPromoteFromNoteInput from) {
        return new GitLabTimelineEventPromoteFromNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .noteId(from.noteId());
    }

    public GitLabTimelineEventPromoteFromNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelineEventPromoteFromNoteInputBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabTimelineEventPromoteFromNoteInput build() {
        return new GitLabTimelineEventPromoteFromNoteInput(clientMutationId, noteId);
    }
}
