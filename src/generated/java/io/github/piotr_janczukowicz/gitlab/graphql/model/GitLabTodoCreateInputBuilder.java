package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTodoCreateInputBuilder {

    private String clientMutationId;
    private String targetId;
    private String noteId;

    private GitLabTodoCreateInputBuilder() {}

    public static GitLabTodoCreateInputBuilder builder() {
        return new GitLabTodoCreateInputBuilder();
    }

    public static GitLabTodoCreateInputBuilder builder(final GitLabTodoCreateInput from) {
        return new GitLabTodoCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .targetId(from.targetId())
                .noteId(from.noteId());
    }

    public GitLabTodoCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoCreateInputBuilder targetId(final String targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitLabTodoCreateInputBuilder noteId(final String noteId) {
        this.noteId = noteId;
        return this;
    }

    public GitLabTodoCreateInput build() {
        return new GitLabTodoCreateInput(clientMutationId, targetId, noteId);
    }
}
