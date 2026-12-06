package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateNoteInputBuilder {

    private String clientMutationId;
    private String id;
    private String body;

    private GitLabUpdateNoteInputBuilder() {}

    public static GitLabUpdateNoteInputBuilder builder() {
        return new GitLabUpdateNoteInputBuilder();
    }

    public static GitLabUpdateNoteInputBuilder builder(final GitLabUpdateNoteInput from) {
        return new GitLabUpdateNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .body(from.body());
    }

    public GitLabUpdateNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateNoteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUpdateNoteInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabUpdateNoteInput build() {
        return new GitLabUpdateNoteInput(clientMutationId, id, body);
    }
}
