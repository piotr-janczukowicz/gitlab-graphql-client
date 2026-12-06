package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogItemVersionRestoreInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean deprecateCurrent;

    private GitLabAiCatalogItemVersionRestoreInputBuilder() {}

    public static GitLabAiCatalogItemVersionRestoreInputBuilder builder() {
        return new GitLabAiCatalogItemVersionRestoreInputBuilder();
    }

    public static GitLabAiCatalogItemVersionRestoreInputBuilder builder(final GitLabAiCatalogItemVersionRestoreInput from) {
        return new GitLabAiCatalogItemVersionRestoreInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .deprecateCurrent(from.deprecateCurrent());
    }

    public GitLabAiCatalogItemVersionRestoreInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogItemVersionRestoreInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogItemVersionRestoreInputBuilder deprecateCurrent(final Boolean deprecateCurrent) {
        this.deprecateCurrent = deprecateCurrent;
        return this;
    }

    public GitLabAiCatalogItemVersionRestoreInput build() {
        return new GitLabAiCatalogItemVersionRestoreInput(clientMutationId, id, deprecateCurrent);
    }
}
