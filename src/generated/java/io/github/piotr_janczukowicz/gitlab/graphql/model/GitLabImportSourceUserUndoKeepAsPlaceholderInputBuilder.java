package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder() {}

    public static GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder builder() {
        return new GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder();
    }

    public static GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder builder(final GitLabImportSourceUserUndoKeepAsPlaceholderInput from) {
        return new GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserUndoKeepAsPlaceholderInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabImportSourceUserUndoKeepAsPlaceholderInput build() {
        return new GitLabImportSourceUserUndoKeepAsPlaceholderInput(clientMutationId, id);
    }
}
