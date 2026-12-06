package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerVirtualRegistryUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private String description;
    private String id;

    private GitLabContainerVirtualRegistryUpdateInputBuilder() {}

    public static GitLabContainerVirtualRegistryUpdateInputBuilder builder() {
        return new GitLabContainerVirtualRegistryUpdateInputBuilder();
    }

    public static GitLabContainerVirtualRegistryUpdateInputBuilder builder(final GitLabContainerVirtualRegistryUpdateInput from) {
        return new GitLabContainerVirtualRegistryUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .description(from.description())
                .id(from.id());
    }

    public GitLabContainerVirtualRegistryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerVirtualRegistryUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerVirtualRegistryUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabContainerVirtualRegistryUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerVirtualRegistryUpdateInput build() {
        return new GitLabContainerVirtualRegistryUpdateInput(clientMutationId, name, description, id);
    }
}
