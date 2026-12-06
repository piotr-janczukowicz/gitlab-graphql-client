package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogItemConsumerDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabAiCatalogItemConsumerDeleteInputBuilder() {}

    public static GitLabAiCatalogItemConsumerDeleteInputBuilder builder() {
        return new GitLabAiCatalogItemConsumerDeleteInputBuilder();
    }

    public static GitLabAiCatalogItemConsumerDeleteInputBuilder builder(final GitLabAiCatalogItemConsumerDeleteInput from) {
        return new GitLabAiCatalogItemConsumerDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabAiCatalogItemConsumerDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogItemConsumerDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogItemConsumerDeleteInput build() {
        return new GitLabAiCatalogItemConsumerDeleteInput(clientMutationId, id);
    }
}
