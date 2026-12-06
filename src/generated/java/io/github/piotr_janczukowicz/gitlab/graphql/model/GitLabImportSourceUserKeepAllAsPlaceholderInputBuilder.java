package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder {

    private String clientMutationId;
    private String namespaceId;

    private GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder() {}

    public static GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder builder() {
        return new GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder();
    }

    public static GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder builder(final GitLabImportSourceUserKeepAllAsPlaceholderInput from) {
        return new GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceId(from.namespaceId());
    }

    public GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserKeepAllAsPlaceholderInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabImportSourceUserKeepAllAsPlaceholderInput build() {
        return new GitLabImportSourceUserKeepAllAsPlaceholderInput(clientMutationId, namespaceId);
    }
}
