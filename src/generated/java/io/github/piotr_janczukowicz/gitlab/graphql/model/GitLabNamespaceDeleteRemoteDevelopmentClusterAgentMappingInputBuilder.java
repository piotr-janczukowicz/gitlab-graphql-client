package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder {

    private String clientMutationId;
    private String clusterAgentId;
    private String namespaceId;

    private GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder() {}

    public static GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder builder() {
        return new GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder();
    }

    public static GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder builder(final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput from) {
        return new GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .clusterAgentId(from.clusterAgentId())
                .namespaceId(from.namespaceId());
    }

    public GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput build() {
        return new GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput(clientMutationId, clusterAgentId, namespaceId);
    }
}
