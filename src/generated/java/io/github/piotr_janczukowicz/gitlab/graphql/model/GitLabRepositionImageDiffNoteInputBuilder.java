package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositionImageDiffNoteInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabUpdateDiffImagePositionInput position;

    private GitLabRepositionImageDiffNoteInputBuilder() {}

    public static GitLabRepositionImageDiffNoteInputBuilder builder() {
        return new GitLabRepositionImageDiffNoteInputBuilder();
    }

    public static GitLabRepositionImageDiffNoteInputBuilder builder(final GitLabRepositionImageDiffNoteInput from) {
        return new GitLabRepositionImageDiffNoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .position(from.position());
    }

    public GitLabRepositionImageDiffNoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRepositionImageDiffNoteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabRepositionImageDiffNoteInputBuilder position(final GitLabUpdateDiffImagePositionInput position) {
        this.position = position;
        return this;
    }

    public GitLabRepositionImageDiffNoteInput build() {
        return new GitLabRepositionImageDiffNoteInput(clientMutationId, id, position);
    }
}
