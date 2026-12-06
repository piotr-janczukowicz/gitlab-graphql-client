package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCreateLatestDiffNoteInputBuilder {

    private String clientMutationId;
    private String body;
    private Boolean internal;
    private String filePath;
    private Integer newLine;
    private Integer oldLine;
    private Integer endNewLine;
    private Integer endOldLine;
    private String noteableId;
    private String headSha;

    private GitLabCreateLatestDiffNoteInputBuilder() {}

    public static GitLabCreateLatestDiffNoteInputBuilder builder() {
        return new GitLabCreateLatestDiffNoteInputBuilder();
    }

    public static GitLabCreateLatestDiffNoteInputBuilder builder(final GitLabCreateLatestDiffNoteInput from) {
        return new GitLabCreateLatestDiffNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .body(from.body())
                .internal(from.internal())
                .filePath(from.filePath())
                .newLine(from.newLine())
                .oldLine(from.oldLine())
                .endNewLine(from.endNewLine())
                .endOldLine(from.endOldLine())
                .noteableId(from.noteableId())
                .headSha(from.headSha());
    }

    public GitLabCreateLatestDiffNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder internal(final Boolean internal) {
        this.internal = internal;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder newLine(final Integer newLine) {
        this.newLine = newLine;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder oldLine(final Integer oldLine) {
        this.oldLine = oldLine;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder endNewLine(final Integer endNewLine) {
        this.endNewLine = endNewLine;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder endOldLine(final Integer endOldLine) {
        this.endOldLine = endOldLine;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder noteableId(final String noteableId) {
        this.noteableId = noteableId;
        return this;
    }

    public GitLabCreateLatestDiffNoteInputBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitLabCreateLatestDiffNoteInput build() {
        return new GitLabCreateLatestDiffNoteInput(clientMutationId, body, internal, filePath, newLine, oldLine, endNewLine, endOldLine, noteableId, headSha);
    }
}
