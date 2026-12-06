package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenUpstreamCacheDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMavenUpstreamCacheDeleteInputBuilder() {}

    public static GitLabMavenUpstreamCacheDeleteInputBuilder builder() {
        return new GitLabMavenUpstreamCacheDeleteInputBuilder();
    }

    public static GitLabMavenUpstreamCacheDeleteInputBuilder builder(final GitLabMavenUpstreamCacheDeleteInput from) {
        return new GitLabMavenUpstreamCacheDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMavenUpstreamCacheDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenUpstreamCacheDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenUpstreamCacheDeleteInput build() {
        return new GitLabMavenUpstreamCacheDeleteInput(clientMutationId, id);
    }
}
