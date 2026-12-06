package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTimelogDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabTimelogDeleteInputBuilder() {}

    public static GitLabTimelogDeleteInputBuilder builder() {
        return new GitLabTimelogDeleteInputBuilder();
    }

    public static GitLabTimelogDeleteInputBuilder builder(final GitLabTimelogDeleteInput from) {
        return new GitLabTimelogDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabTimelogDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTimelogDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTimelogDeleteInput build() {
        return new GitLabTimelogDeleteInput(clientMutationId, id);
    }
}
