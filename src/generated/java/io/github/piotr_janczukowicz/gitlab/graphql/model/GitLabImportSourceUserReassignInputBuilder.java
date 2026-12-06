package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserReassignInputBuilder {

    private String clientMutationId;
    private String id;
    private String assigneeUserId;

    private GitLabImportSourceUserReassignInputBuilder() {}

    public static GitLabImportSourceUserReassignInputBuilder builder() {
        return new GitLabImportSourceUserReassignInputBuilder();
    }

    public static GitLabImportSourceUserReassignInputBuilder builder(final GitLabImportSourceUserReassignInput from) {
        return new GitLabImportSourceUserReassignInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .assigneeUserId(from.assigneeUserId());
    }

    public GitLabImportSourceUserReassignInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserReassignInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabImportSourceUserReassignInputBuilder assigneeUserId(final String assigneeUserId) {
        this.assigneeUserId = assigneeUserId;
        return this;
    }

    public GitLabImportSourceUserReassignInput build() {
        return new GitLabImportSourceUserReassignInput(clientMutationId, id, assigneeUserId);
    }
}
