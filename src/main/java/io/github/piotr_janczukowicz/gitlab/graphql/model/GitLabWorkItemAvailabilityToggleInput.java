package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemAvailabilityToggleInput(
        @Nullable String clientMutationId,
        String fullPath,
        String workItemTypeId,
        GitLabWorkItemAvailabilityAction action,
        GitLabWorkItemAvailabilityScope scope) {
    public GitLabWorkItemAvailabilityToggleInput {
        requireNonNull(fullPath, "fullPath");
        requireNonNull(workItemTypeId, "workItemTypeId");
        requireNonNull(action, "action");
        requireNonNull(scope, "scope");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("workItemTypeId", workItemTypeId)
                .value("action", action, GitLabWorkItemAvailabilityAction::value)
                .value("scope", scope, GitLabWorkItemAvailabilityScope::value)
                .build();
    }
}
