package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDestroyNoteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDestroyNoteInputBuilder() {}

    public static GitLabDestroyNoteInputBuilder builder() {
        return new GitLabDestroyNoteInputBuilder();
    }

    public static GitLabDestroyNoteInputBuilder builder(final GitLabDestroyNoteInput from) {
        return new GitLabDestroyNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDestroyNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDestroyNoteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDestroyNoteInput build() {
        return new GitLabDestroyNoteInput(clientMutationId, id);
    }
}
