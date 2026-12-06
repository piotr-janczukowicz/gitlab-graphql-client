package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationDeleteClusterAgentMappingInputBuilder {

    private String clientMutationId;
    private String clusterAgentId;
    private String organizationId;

    private GitLabOrganizationDeleteClusterAgentMappingInputBuilder() {}

    public static GitLabOrganizationDeleteClusterAgentMappingInputBuilder builder() {
        return new GitLabOrganizationDeleteClusterAgentMappingInputBuilder();
    }

    public static GitLabOrganizationDeleteClusterAgentMappingInputBuilder builder(final GitLabOrganizationDeleteClusterAgentMappingInput from) {
        return new GitLabOrganizationDeleteClusterAgentMappingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .clusterAgentId(from.clusterAgentId())
                .organizationId(from.organizationId());
    }

    public GitLabOrganizationDeleteClusterAgentMappingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationDeleteClusterAgentMappingInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabOrganizationDeleteClusterAgentMappingInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabOrganizationDeleteClusterAgentMappingInput build() {
        return new GitLabOrganizationDeleteClusterAgentMappingInput(clientMutationId, clusterAgentId, organizationId);
    }
}
