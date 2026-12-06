package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceBanDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabNamespaceBanDestroyInputBuilder() {}

    public static GitLabNamespaceBanDestroyInputBuilder builder() {
        return new GitLabNamespaceBanDestroyInputBuilder();
    }

    public static GitLabNamespaceBanDestroyInputBuilder builder(final GitLabNamespaceBanDestroyInput from) {
        return new GitLabNamespaceBanDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabNamespaceBanDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespaceBanDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNamespaceBanDestroyInput build() {
        return new GitLabNamespaceBanDestroyInput(clientMutationId, id);
    }
}
