package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserCancelReassignmentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabImportSourceUserCancelReassignmentInputBuilder() {}

    public static GitLabImportSourceUserCancelReassignmentInputBuilder builder() {
        return new GitLabImportSourceUserCancelReassignmentInputBuilder();
    }

    public static GitLabImportSourceUserCancelReassignmentInputBuilder builder(final GitLabImportSourceUserCancelReassignmentInput from) {
        return new GitLabImportSourceUserCancelReassignmentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabImportSourceUserCancelReassignmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserCancelReassignmentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabImportSourceUserCancelReassignmentInput build() {
        return new GitLabImportSourceUserCancelReassignmentInput(clientMutationId, id);
    }
}
