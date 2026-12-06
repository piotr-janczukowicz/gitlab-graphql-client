package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProcessUserBillablePromotionRequestInput(
        @Nullable String clientMutationId, String userId, GitLabMemberApprovalStatusType status) {
    public GitLabProcessUserBillablePromotionRequestInput {
        requireNonNull(userId, "userId");
        requireNonNull(status, "status");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("userId", userId)
                .value("status", status, GitLabMemberApprovalStatusType::value)
                .build();
    }
}
