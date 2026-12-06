package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenVirtualRegistryDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMavenVirtualRegistryDeleteInputBuilder() {}

    public static GitLabMavenVirtualRegistryDeleteInputBuilder builder() {
        return new GitLabMavenVirtualRegistryDeleteInputBuilder();
    }

    public static GitLabMavenVirtualRegistryDeleteInputBuilder builder(final GitLabMavenVirtualRegistryDeleteInput from) {
        return new GitLabMavenVirtualRegistryDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMavenVirtualRegistryDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenVirtualRegistryDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenVirtualRegistryDeleteInput build() {
        return new GitLabMavenVirtualRegistryDeleteInput(clientMutationId, id);
    }
}
