package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiFlowTriggerCreateInput(
        @Nullable String clientMutationId,
        @Nullable String projectPath,
        @Experimental @Nullable String groupPath,
        @Nullable String userId,
        String description,
        @Nullable List<Integer> eventTypes,
        @Experimental @Nullable GitLabJson filter,
        @Experimental @Nullable GitLabJson goals,
        @Experimental @Nullable String statusOnFinish,
        @Experimental @Nullable Boolean readyMergeRequestsOnFinish,
        @Nullable String configPath,
        @Nullable String aiCatalogItemConsumerId,
        @Experimental @Nullable Boolean active) {
    public GitLabAiFlowTriggerCreateInput {
        requireNonNull(description, "description");
        eventTypes = ListUtils.copy(eventTypes);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("groupPath", groupPath)
                .value("userId", userId)
                .value("description", description)
                .value("eventTypes", eventTypes)
                .value("filter", filter)
                .value("goals", goals)
                .value("statusOnFinish", statusOnFinish)
                .value("readyMergeRequestsOnFinish", readyMergeRequestsOnFinish)
                .value("configPath", configPath)
                .value("aiCatalogItemConsumerId", aiCatalogItemConsumerId)
                .value("active", active)
                .build();
    }
}
