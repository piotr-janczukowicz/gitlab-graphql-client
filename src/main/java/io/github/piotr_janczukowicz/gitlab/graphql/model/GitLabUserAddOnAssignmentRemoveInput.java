package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserAddOnAssignmentRemoveInput(
        @Nullable String clientMutationId, String addOnPurchaseId, String userId) {
    public GitLabUserAddOnAssignmentRemoveInput {
        requireNonNull(addOnPurchaseId, "addOnPurchaseId");
        requireNonNull(userId, "userId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("addOnPurchaseId", addOnPurchaseId)
                .value("userId", userId)
                .build();
    }
}
