package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIterationDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabIterationDeleteInputBuilder() {}

    public static GitLabIterationDeleteInputBuilder builder() {
        return new GitLabIterationDeleteInputBuilder();
    }

    public static GitLabIterationDeleteInputBuilder builder(final GitLabIterationDeleteInput from) {
        return new GitLabIterationDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabIterationDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIterationDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabIterationDeleteInput build() {
        return new GitLabIterationDeleteInput(clientMutationId, id);
    }
}
