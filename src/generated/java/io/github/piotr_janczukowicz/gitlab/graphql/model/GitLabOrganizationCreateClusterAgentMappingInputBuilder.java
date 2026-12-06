package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationCreateClusterAgentMappingInputBuilder {

    private String clientMutationId;
    private String clusterAgentId;
    private String organizationId;

    private GitLabOrganizationCreateClusterAgentMappingInputBuilder() {}

    public static GitLabOrganizationCreateClusterAgentMappingInputBuilder builder() {
        return new GitLabOrganizationCreateClusterAgentMappingInputBuilder();
    }

    public static GitLabOrganizationCreateClusterAgentMappingInputBuilder builder(final GitLabOrganizationCreateClusterAgentMappingInput from) {
        return new GitLabOrganizationCreateClusterAgentMappingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .clusterAgentId(from.clusterAgentId())
                .organizationId(from.organizationId());
    }

    public GitLabOrganizationCreateClusterAgentMappingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationCreateClusterAgentMappingInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabOrganizationCreateClusterAgentMappingInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabOrganizationCreateClusterAgentMappingInput build() {
        return new GitLabOrganizationCreateClusterAgentMappingInput(clientMutationId, clusterAgentId, organizationId);
    }
}
