package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogAgentDeleteInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean forceHardDelete;

    private GitLabAiCatalogAgentDeleteInputBuilder() {}

    public static GitLabAiCatalogAgentDeleteInputBuilder builder() {
        return new GitLabAiCatalogAgentDeleteInputBuilder();
    }

    public static GitLabAiCatalogAgentDeleteInputBuilder builder(final GitLabAiCatalogAgentDeleteInput from) {
        return new GitLabAiCatalogAgentDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .forceHardDelete(from.forceHardDelete());
    }

    public GitLabAiCatalogAgentDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogAgentDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogAgentDeleteInputBuilder forceHardDelete(final Boolean forceHardDelete) {
        this.forceHardDelete = forceHardDelete;
        return this;
    }

    public GitLabAiCatalogAgentDeleteInput build() {
        return new GitLabAiCatalogAgentDeleteInput(clientMutationId, id, forceHardDelete);
    }
}
