package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserRetryFailedReassignmentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabImportSourceUserRetryFailedReassignmentInputBuilder() {}

    public static GitLabImportSourceUserRetryFailedReassignmentInputBuilder builder() {
        return new GitLabImportSourceUserRetryFailedReassignmentInputBuilder();
    }

    public static GitLabImportSourceUserRetryFailedReassignmentInputBuilder builder(final GitLabImportSourceUserRetryFailedReassignmentInput from) {
        return new GitLabImportSourceUserRetryFailedReassignmentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabImportSourceUserRetryFailedReassignmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserRetryFailedReassignmentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabImportSourceUserRetryFailedReassignmentInput build() {
        return new GitLabImportSourceUserRetryFailedReassignmentInput(clientMutationId, id);
    }
}
