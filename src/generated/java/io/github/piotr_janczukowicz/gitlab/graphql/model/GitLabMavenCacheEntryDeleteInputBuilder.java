package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenCacheEntryDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabMavenCacheEntryDeleteInputBuilder() {}

    public static GitLabMavenCacheEntryDeleteInputBuilder builder() {
        return new GitLabMavenCacheEntryDeleteInputBuilder();
    }

    public static GitLabMavenCacheEntryDeleteInputBuilder builder(final GitLabMavenCacheEntryDeleteInput from) {
        return new GitLabMavenCacheEntryDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabMavenCacheEntryDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenCacheEntryDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenCacheEntryDeleteInput build() {
        return new GitLabMavenCacheEntryDeleteInput(clientMutationId, id);
    }
}
