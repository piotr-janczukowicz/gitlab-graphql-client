package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserAddOnAssignmentRemoveInputBuilder {

    private String clientMutationId;
    private String addOnPurchaseId;
    private String userId;

    private GitLabUserAddOnAssignmentRemoveInputBuilder() {}

    public static GitLabUserAddOnAssignmentRemoveInputBuilder builder() {
        return new GitLabUserAddOnAssignmentRemoveInputBuilder();
    }

    public static GitLabUserAddOnAssignmentRemoveInputBuilder builder(final GitLabUserAddOnAssignmentRemoveInput from) {
        return new GitLabUserAddOnAssignmentRemoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .addOnPurchaseId(from.addOnPurchaseId())
                .userId(from.userId());
    }

    public GitLabUserAddOnAssignmentRemoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserAddOnAssignmentRemoveInputBuilder addOnPurchaseId(final String addOnPurchaseId) {
        this.addOnPurchaseId = addOnPurchaseId;
        return this;
    }

    public GitLabUserAddOnAssignmentRemoveInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabUserAddOnAssignmentRemoveInput build() {
        return new GitLabUserAddOnAssignmentRemoveInput(clientMutationId, addOnPurchaseId, userId);
    }
}
