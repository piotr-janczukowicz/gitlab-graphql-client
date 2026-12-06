package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerVirtualRegistryCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String name;
    private String description;

    private GitLabContainerVirtualRegistryCreateInputBuilder() {}

    public static GitLabContainerVirtualRegistryCreateInputBuilder builder() {
        return new GitLabContainerVirtualRegistryCreateInputBuilder();
    }

    public static GitLabContainerVirtualRegistryCreateInputBuilder builder(final GitLabContainerVirtualRegistryCreateInput from) {
        return new GitLabContainerVirtualRegistryCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .name(from.name())
                .description(from.description());
    }

    public GitLabContainerVirtualRegistryCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerVirtualRegistryCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabContainerVirtualRegistryCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerVirtualRegistryCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabContainerVirtualRegistryCreateInput build() {
        return new GitLabContainerVirtualRegistryCreateInput(clientMutationId, groupPath, name, description);
    }
}
