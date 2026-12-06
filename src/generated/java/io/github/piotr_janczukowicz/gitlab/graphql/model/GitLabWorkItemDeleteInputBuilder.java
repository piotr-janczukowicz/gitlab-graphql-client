package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemDeleteInputBuilder() {}

    public static GitLabWorkItemDeleteInputBuilder builder() {
        return new GitLabWorkItemDeleteInputBuilder();
    }

    public static GitLabWorkItemDeleteInputBuilder builder(final GitLabWorkItemDeleteInput from) {
        return new GitLabWorkItemDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemDeleteInput build() {
        return new GitLabWorkItemDeleteInput(clientMutationId, id);
    }
}
