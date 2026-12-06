package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerUpstreamCacheDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabContainerUpstreamCacheDeleteInputBuilder() {}

    public static GitLabContainerUpstreamCacheDeleteInputBuilder builder() {
        return new GitLabContainerUpstreamCacheDeleteInputBuilder();
    }

    public static GitLabContainerUpstreamCacheDeleteInputBuilder builder(final GitLabContainerUpstreamCacheDeleteInput from) {
        return new GitLabContainerUpstreamCacheDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabContainerUpstreamCacheDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerUpstreamCacheDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerUpstreamCacheDeleteInput build() {
        return new GitLabContainerUpstreamCacheDeleteInput(clientMutationId, id);
    }
}
