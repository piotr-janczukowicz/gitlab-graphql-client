package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabValueStreamDestroyInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabValueStreamDestroyInputBuilder() {}

    public static GitLabValueStreamDestroyInputBuilder builder() {
        return new GitLabValueStreamDestroyInputBuilder();
    }

    public static GitLabValueStreamDestroyInputBuilder builder(final GitLabValueStreamDestroyInput from) {
        return new GitLabValueStreamDestroyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabValueStreamDestroyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabValueStreamDestroyInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabValueStreamDestroyInput build() {
        return new GitLabValueStreamDestroyInput(clientMutationId, id);
    }
}
