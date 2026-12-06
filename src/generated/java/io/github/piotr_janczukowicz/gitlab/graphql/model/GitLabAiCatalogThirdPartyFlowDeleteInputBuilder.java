package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogThirdPartyFlowDeleteInputBuilder {

    private String clientMutationId;
    private String id;
    private Boolean forceHardDelete;

    private GitLabAiCatalogThirdPartyFlowDeleteInputBuilder() {}

    public static GitLabAiCatalogThirdPartyFlowDeleteInputBuilder builder() {
        return new GitLabAiCatalogThirdPartyFlowDeleteInputBuilder();
    }

    public static GitLabAiCatalogThirdPartyFlowDeleteInputBuilder builder(final GitLabAiCatalogThirdPartyFlowDeleteInput from) {
        return new GitLabAiCatalogThirdPartyFlowDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .forceHardDelete(from.forceHardDelete());
    }

    public GitLabAiCatalogThirdPartyFlowDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowDeleteInputBuilder forceHardDelete(final Boolean forceHardDelete) {
        this.forceHardDelete = forceHardDelete;
        return this;
    }

    public GitLabAiCatalogThirdPartyFlowDeleteInput build() {
        return new GitLabAiCatalogThirdPartyFlowDeleteInput(clientMutationId, id, forceHardDelete);
    }
}
