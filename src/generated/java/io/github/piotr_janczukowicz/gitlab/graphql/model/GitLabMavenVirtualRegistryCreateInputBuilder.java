package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenVirtualRegistryCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String name;
    private String description;

    private GitLabMavenVirtualRegistryCreateInputBuilder() {}

    public static GitLabMavenVirtualRegistryCreateInputBuilder builder() {
        return new GitLabMavenVirtualRegistryCreateInputBuilder();
    }

    public static GitLabMavenVirtualRegistryCreateInputBuilder builder(final GitLabMavenVirtualRegistryCreateInput from) {
        return new GitLabMavenVirtualRegistryCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .name(from.name())
                .description(from.description());
    }

    public GitLabMavenVirtualRegistryCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenVirtualRegistryCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabMavenVirtualRegistryCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMavenVirtualRegistryCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMavenVirtualRegistryCreateInput build() {
        return new GitLabMavenVirtualRegistryCreateInput(clientMutationId, groupPath, name, description);
    }
}
