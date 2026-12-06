package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogFlowDeleteInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean forceHardDelete;

    private GitLabAiCatalogFlowDeleteInputBuilder() {}

    public static GitLabAiCatalogFlowDeleteInputBuilder builder() {
        return new GitLabAiCatalogFlowDeleteInputBuilder();
    }

    public static GitLabAiCatalogFlowDeleteInputBuilder builder(final GitLabAiCatalogFlowDeleteInput from) {
        return new GitLabAiCatalogFlowDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .forceHardDelete(from.forceHardDelete());
    }

    public GitLabAiCatalogFlowDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogFlowDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogFlowDeleteInputBuilder forceHardDelete(final Boolean forceHardDelete) {
        this.forceHardDelete = forceHardDelete;
        return this;
    }

    public GitLabAiCatalogFlowDeleteInput build() {
        return new GitLabAiCatalogFlowDeleteInput(clientMutationId, id, forceHardDelete);
    }
}
