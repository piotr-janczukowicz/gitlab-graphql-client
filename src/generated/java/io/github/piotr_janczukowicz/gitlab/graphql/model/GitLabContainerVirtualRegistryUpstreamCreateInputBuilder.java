package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerVirtualRegistryUpstreamCreateInputBuilder {

    private String clientMutationId;
    private String registryId;
    private String upstreamId;

    private GitLabContainerVirtualRegistryUpstreamCreateInputBuilder() {}

    public static GitLabContainerVirtualRegistryUpstreamCreateInputBuilder builder() {
        return new GitLabContainerVirtualRegistryUpstreamCreateInputBuilder();
    }

    public static GitLabContainerVirtualRegistryUpstreamCreateInputBuilder builder(final GitLabContainerVirtualRegistryUpstreamCreateInput from) {
        return new GitLabContainerVirtualRegistryUpstreamCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .registryId(from.registryId())
                .upstreamId(from.upstreamId());
    }

    public GitLabContainerVirtualRegistryUpstreamCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamCreateInputBuilder registryId(final String registryId) {
        this.registryId = registryId;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamCreateInputBuilder upstreamId(final String upstreamId) {
        this.upstreamId = upstreamId;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamCreateInput build() {
        return new GitLabContainerVirtualRegistryUpstreamCreateInput(clientMutationId, registryId, upstreamId);
    }
}
