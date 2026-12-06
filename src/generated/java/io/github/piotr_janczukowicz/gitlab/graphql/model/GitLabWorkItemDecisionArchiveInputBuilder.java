package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemDecisionArchiveInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemDecisionArchiveInputBuilder() {}

    public static GitLabWorkItemDecisionArchiveInputBuilder builder() {
        return new GitLabWorkItemDecisionArchiveInputBuilder();
    }

    public static GitLabWorkItemDecisionArchiveInputBuilder builder(final GitLabWorkItemDecisionArchiveInput from) {
        return new GitLabWorkItemDecisionArchiveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemDecisionArchiveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemDecisionArchiveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemDecisionArchiveInput build() {
        return new GitLabWorkItemDecisionArchiveInput(clientMutationId, id);
    }
}
