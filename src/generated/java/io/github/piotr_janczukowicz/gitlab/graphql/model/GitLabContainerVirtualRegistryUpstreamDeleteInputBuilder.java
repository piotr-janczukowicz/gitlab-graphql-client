package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder {

    private String clientMutationId;
    private String upstreamId;

    private GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder() {}

    public static GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder builder() {
        return new GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder();
    }

    public static GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder builder(final GitLabContainerVirtualRegistryUpstreamDeleteInput from) {
        return new GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .upstreamId(from.upstreamId());
    }

    public GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder upstreamId(final String upstreamId) {
        this.upstreamId = upstreamId;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamDeleteInput build() {
        return new GitLabContainerVirtualRegistryUpstreamDeleteInput(clientMutationId, upstreamId);
    }
}
