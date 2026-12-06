package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenVirtualRegistryUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private String description;
    private String id;

    private GitLabMavenVirtualRegistryUpdateInputBuilder() {}

    public static GitLabMavenVirtualRegistryUpdateInputBuilder builder() {
        return new GitLabMavenVirtualRegistryUpdateInputBuilder();
    }

    public static GitLabMavenVirtualRegistryUpdateInputBuilder builder(final GitLabMavenVirtualRegistryUpdateInput from) {
        return new GitLabMavenVirtualRegistryUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .description(from.description())
                .id(from.id());
    }

    public GitLabMavenVirtualRegistryUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenVirtualRegistryUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMavenVirtualRegistryUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMavenVirtualRegistryUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenVirtualRegistryUpdateInput build() {
        return new GitLabMavenVirtualRegistryUpdateInput(clientMutationId, name, description, id);
    }
}
