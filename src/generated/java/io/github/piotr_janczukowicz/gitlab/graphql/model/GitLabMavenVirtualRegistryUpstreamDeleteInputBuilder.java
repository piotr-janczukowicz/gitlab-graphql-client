package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder {

    private String clientMutationId;
    private String upstreamId;

    private GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder() {}

    public static GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder builder() {
        return new GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder();
    }

    public static GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder builder(final GitLabMavenVirtualRegistryUpstreamDeleteInput from) {
        return new GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .upstreamId(from.upstreamId());
    }

    public GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenVirtualRegistryUpstreamDeleteInputBuilder upstreamId(final String upstreamId) {
        this.upstreamId = upstreamId;
        return this;
    }

    public GitLabMavenVirtualRegistryUpstreamDeleteInput build() {
        return new GitLabMavenVirtualRegistryUpstreamDeleteInput(clientMutationId, upstreamId);
    }
}
