package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserKeepAsPlaceholderInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabImportSourceUserKeepAsPlaceholderInputBuilder() {}

    public static GitLabImportSourceUserKeepAsPlaceholderInputBuilder builder() {
        return new GitLabImportSourceUserKeepAsPlaceholderInputBuilder();
    }

    public static GitLabImportSourceUserKeepAsPlaceholderInputBuilder builder(final GitLabImportSourceUserKeepAsPlaceholderInput from) {
        return new GitLabImportSourceUserKeepAsPlaceholderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabImportSourceUserKeepAsPlaceholderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserKeepAsPlaceholderInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabImportSourceUserKeepAsPlaceholderInput build() {
        return new GitLabImportSourceUserKeepAsPlaceholderInput(clientMutationId, id);
    }
}
