package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserAddOnAssignmentBulkCreateInput(
        @Nullable String clientMutationId, String addOnPurchaseId, List<String> userIds) {
    public GitLabUserAddOnAssignmentBulkCreateInput {
        requireNonNull(addOnPurchaseId, "addOnPurchaseId");
        userIds = ListUtils.copyOf(userIds, "userIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("addOnPurchaseId", addOnPurchaseId)
                .value("userIds", userIds)
                .build();
    }
}
