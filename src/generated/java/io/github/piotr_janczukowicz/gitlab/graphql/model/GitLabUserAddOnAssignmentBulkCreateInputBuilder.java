package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserAddOnAssignmentBulkCreateInputBuilder {

    private String clientMutationId;
    private String addOnPurchaseId;
    private List<String> userIds;

    private GitLabUserAddOnAssignmentBulkCreateInputBuilder() {}

    public static GitLabUserAddOnAssignmentBulkCreateInputBuilder builder() {
        return new GitLabUserAddOnAssignmentBulkCreateInputBuilder();
    }

    public static GitLabUserAddOnAssignmentBulkCreateInputBuilder builder(final GitLabUserAddOnAssignmentBulkCreateInput from) {
        return new GitLabUserAddOnAssignmentBulkCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .addOnPurchaseId(from.addOnPurchaseId())
                .userIds(from.userIds());
    }

    public GitLabUserAddOnAssignmentBulkCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserAddOnAssignmentBulkCreateInputBuilder addOnPurchaseId(final String addOnPurchaseId) {
        this.addOnPurchaseId = addOnPurchaseId;
        return this;
    }

    public GitLabUserAddOnAssignmentBulkCreateInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabUserAddOnAssignmentBulkCreateInput build() {
        return new GitLabUserAddOnAssignmentBulkCreateInput(clientMutationId, addOnPurchaseId, userIds);
    }
}
