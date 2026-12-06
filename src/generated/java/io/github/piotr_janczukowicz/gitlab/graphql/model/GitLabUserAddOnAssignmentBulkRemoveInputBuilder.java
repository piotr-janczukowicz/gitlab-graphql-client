package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserAddOnAssignmentBulkRemoveInputBuilder {

    private String clientMutationId;
    private String addOnPurchaseId;
    private List<String> userIds;

    private GitLabUserAddOnAssignmentBulkRemoveInputBuilder() {}

    public static GitLabUserAddOnAssignmentBulkRemoveInputBuilder builder() {
        return new GitLabUserAddOnAssignmentBulkRemoveInputBuilder();
    }

    public static GitLabUserAddOnAssignmentBulkRemoveInputBuilder builder(final GitLabUserAddOnAssignmentBulkRemoveInput from) {
        return new GitLabUserAddOnAssignmentBulkRemoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .addOnPurchaseId(from.addOnPurchaseId())
                .userIds(from.userIds());
    }

    public GitLabUserAddOnAssignmentBulkRemoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserAddOnAssignmentBulkRemoveInputBuilder addOnPurchaseId(final String addOnPurchaseId) {
        this.addOnPurchaseId = addOnPurchaseId;
        return this;
    }

    public GitLabUserAddOnAssignmentBulkRemoveInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabUserAddOnAssignmentBulkRemoveInput build() {
        return new GitLabUserAddOnAssignmentBulkRemoveInput(clientMutationId, addOnPurchaseId, userIds);
    }
}
