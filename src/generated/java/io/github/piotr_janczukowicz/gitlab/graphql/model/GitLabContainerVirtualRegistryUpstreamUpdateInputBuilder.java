package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder {

    private String clientMutationId;
    private Integer position;
    private String id;

    private GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder() {}

    public static GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder builder() {
        return new GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder();
    }

    public static GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder builder(final GitLabContainerVirtualRegistryUpstreamUpdateInput from) {
        return new GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .position(from.position())
                .id(from.id());
    }

    public GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerVirtualRegistryUpstreamUpdateInput build() {
        return new GitLabContainerVirtualRegistryUpstreamUpdateInput(clientMutationId, position, id);
    }
}
