package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNoteConvertToThreadInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabNoteConvertToThreadInputBuilder() {}

    public static GitLabNoteConvertToThreadInputBuilder builder() {
        return new GitLabNoteConvertToThreadInputBuilder();
    }

    public static GitLabNoteConvertToThreadInputBuilder builder(final GitLabNoteConvertToThreadInput from) {
        return new GitLabNoteConvertToThreadInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabNoteConvertToThreadInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNoteConvertToThreadInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNoteConvertToThreadInput build() {
        return new GitLabNoteConvertToThreadInput(clientMutationId, id);
    }
}
