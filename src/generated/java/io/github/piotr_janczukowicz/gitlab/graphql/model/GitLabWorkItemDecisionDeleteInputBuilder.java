package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemDecisionDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemDecisionDeleteInputBuilder() {}

    public static GitLabWorkItemDecisionDeleteInputBuilder builder() {
        return new GitLabWorkItemDecisionDeleteInputBuilder();
    }

    public static GitLabWorkItemDecisionDeleteInputBuilder builder(final GitLabWorkItemDecisionDeleteInput from) {
        return new GitLabWorkItemDecisionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemDecisionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemDecisionDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemDecisionDeleteInput build() {
        return new GitLabWorkItemDecisionDeleteInput(clientMutationId, id);
    }
}
