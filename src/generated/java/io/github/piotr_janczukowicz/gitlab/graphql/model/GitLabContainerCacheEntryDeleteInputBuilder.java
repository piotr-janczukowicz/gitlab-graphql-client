package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerCacheEntryDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabContainerCacheEntryDeleteInputBuilder() {}

    public static GitLabContainerCacheEntryDeleteInputBuilder builder() {
        return new GitLabContainerCacheEntryDeleteInputBuilder();
    }

    public static GitLabContainerCacheEntryDeleteInputBuilder builder(final GitLabContainerCacheEntryDeleteInput from) {
        return new GitLabContainerCacheEntryDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabContainerCacheEntryDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerCacheEntryDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerCacheEntryDeleteInput build() {
        return new GitLabContainerCacheEntryDeleteInput(clientMutationId, id);
    }
}
