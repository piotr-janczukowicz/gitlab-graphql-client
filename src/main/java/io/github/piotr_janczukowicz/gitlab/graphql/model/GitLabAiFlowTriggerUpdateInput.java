package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiFlowTriggerUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String userId,
        @Nullable String description,
        @Nullable List<Integer> eventTypes,
        @Nullable String configPath,
        @Nullable String aiCatalogItemConsumerId,
        @Experimental @Nullable GitLabJson filter,
        @Experimental @Nullable GitLabJson goals,
        @Experimental @Nullable String statusOnFinish,
        @Experimental @Nullable Boolean readyMergeRequestsOnFinish,
        @Experimental @Nullable Boolean active) {
    public GitLabAiFlowTriggerUpdateInput {
        requireNonNull(id, "id");
        eventTypes = ListUtils.copy(eventTypes);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("userId", userId)
                .value("description", description)
                .value("eventTypes", eventTypes)
                .value("configPath", configPath)
                .value("aiCatalogItemConsumerId", aiCatalogItemConsumerId)
                .value("filter", filter)
                .value("goals", goals)
                .value("statusOnFinish", statusOnFinish)
                .value("readyMergeRequestsOnFinish", readyMergeRequestsOnFinish)
                .value("active", active)
                .build();
    }
}
