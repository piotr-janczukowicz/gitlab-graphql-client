package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateImageDiffNoteInputBuilder {

    private String clientMutationId;
    private String id;
    private String body;
    private GitLabUpdateDiffImagePositionInput position;

    private GitLabUpdateImageDiffNoteInputBuilder() {}

    public static GitLabUpdateImageDiffNoteInputBuilder builder() {
        return new GitLabUpdateImageDiffNoteInputBuilder();
    }

    public static GitLabUpdateImageDiffNoteInputBuilder builder(final GitLabUpdateImageDiffNoteInput from) {
        return new GitLabUpdateImageDiffNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .body(from.body())
                .position(from.position());
    }

    public GitLabUpdateImageDiffNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateImageDiffNoteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateImageDiffNoteInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabUpdateImageDiffNoteInputBuilder position(final GitLabUpdateDiffImagePositionInput position) {
        this.position = position;
        return this;
    }

    public GitLabUpdateImageDiffNoteInput build() {
        return new GitLabUpdateImageDiffNoteInput(clientMutationId, id, body, position);
    }
}
