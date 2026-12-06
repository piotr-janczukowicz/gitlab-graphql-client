package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder {

    private String clientMutationId;
    private Integer position;
    private String id;

    private GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder() {}

    public static GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder builder() {
        return new GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder();
    }

    public static GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder builder(final GitLabMavenVirtualRegistryUpstreamUpdateInput from) {
        return new GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .position(from.position())
                .id(from.id());
    }

    public GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitLabMavenVirtualRegistryUpstreamUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenVirtualRegistryUpstreamUpdateInput build() {
        return new GitLabMavenVirtualRegistryUpstreamUpdateInput(clientMutationId, position, id);
    }
}
