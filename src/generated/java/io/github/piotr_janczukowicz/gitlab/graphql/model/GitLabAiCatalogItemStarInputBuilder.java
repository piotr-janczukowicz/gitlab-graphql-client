package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogItemStarInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean starred;

    private GitLabAiCatalogItemStarInputBuilder() {}

    public static GitLabAiCatalogItemStarInputBuilder builder() {
        return new GitLabAiCatalogItemStarInputBuilder();
    }

    public static GitLabAiCatalogItemStarInputBuilder builder(final GitLabAiCatalogItemStarInput from) {
        return new GitLabAiCatalogItemStarInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .starred(from.starred());
    }

    public GitLabAiCatalogItemStarInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogItemStarInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogItemStarInputBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabAiCatalogItemStarInput build() {
        return new GitLabAiCatalogItemStarInput(clientMutationId, id, starred);
    }
}
