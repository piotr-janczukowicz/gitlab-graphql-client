package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder {

    private String clientMutationId;
    private String clusterAgentId;
    private String namespaceId;

    private GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder() {}

    public static GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder builder() {
        return new GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder();
    }

    public static GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder builder(final GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput from) {
        return new GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .clusterAgentId(from.clusterAgentId())
                .namespaceId(from.namespaceId());
    }

    public GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder clusterAgentId(final String clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput build() {
        return new GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingInput(clientMutationId, clusterAgentId, namespaceId);
    }
}
