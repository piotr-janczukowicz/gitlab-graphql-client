package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProcessUserBillablePromotionRequestInputBuilder {

    private String clientMutationId;
    private String userId;
    private GitLabMemberApprovalStatusType status;

    private GitLabProcessUserBillablePromotionRequestInputBuilder() {}

    public static GitLabProcessUserBillablePromotionRequestInputBuilder builder() {
        return new GitLabProcessUserBillablePromotionRequestInputBuilder();
    }

    public static GitLabProcessUserBillablePromotionRequestInputBuilder builder(final GitLabProcessUserBillablePromotionRequestInput from) {
        return new GitLabProcessUserBillablePromotionRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userId(from.userId())
                .status(from.status());
    }

    public GitLabProcessUserBillablePromotionRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProcessUserBillablePromotionRequestInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProcessUserBillablePromotionRequestInputBuilder status(final GitLabMemberApprovalStatusType status) {
        this.status = status;
        return this;
    }

    public GitLabProcessUserBillablePromotionRequestInput build() {
        return new GitLabProcessUserBillablePromotionRequestInput(clientMutationId, userId, status);
    }
}
