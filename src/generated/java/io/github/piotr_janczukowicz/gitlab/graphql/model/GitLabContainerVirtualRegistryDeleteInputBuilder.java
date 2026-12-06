package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerVirtualRegistryDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabContainerVirtualRegistryDeleteInputBuilder() {}

    public static GitLabContainerVirtualRegistryDeleteInputBuilder builder() {
        return new GitLabContainerVirtualRegistryDeleteInputBuilder();
    }

    public static GitLabContainerVirtualRegistryDeleteInputBuilder builder(final GitLabContainerVirtualRegistryDeleteInput from) {
        return new GitLabContainerVirtualRegistryDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabContainerVirtualRegistryDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerVirtualRegistryDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerVirtualRegistryDeleteInput build() {
        return new GitLabContainerVirtualRegistryDeleteInput(clientMutationId, id);
    }
}
