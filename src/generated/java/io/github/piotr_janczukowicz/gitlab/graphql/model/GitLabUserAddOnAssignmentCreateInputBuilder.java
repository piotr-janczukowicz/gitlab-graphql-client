package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserAddOnAssignmentCreateInputBuilder {

    private String clientMutationId;
    private String addOnPurchaseId;
    private String userId;

    private GitLabUserAddOnAssignmentCreateInputBuilder() {}

    public static GitLabUserAddOnAssignmentCreateInputBuilder builder() {
        return new GitLabUserAddOnAssignmentCreateInputBuilder();
    }

    public static GitLabUserAddOnAssignmentCreateInputBuilder builder(final GitLabUserAddOnAssignmentCreateInput from) {
        return new GitLabUserAddOnAssignmentCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .addOnPurchaseId(from.addOnPurchaseId())
                .userId(from.userId());
    }

    public GitLabUserAddOnAssignmentCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserAddOnAssignmentCreateInputBuilder addOnPurchaseId(final String addOnPurchaseId) {
        this.addOnPurchaseId = addOnPurchaseId;
        return this;
    }

    public GitLabUserAddOnAssignmentCreateInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabUserAddOnAssignmentCreateInput build() {
        return new GitLabUserAddOnAssignmentCreateInput(clientMutationId, addOnPurchaseId, userId);
    }
}
