package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogItemConsumerBulkCreateInput(
        @Nullable String clientMutationId,
        String itemId,
        List<String> projectIds,
        @Nullable List<String> triggerTypes,
        @Deprecated(since = "19.3") @Nullable GitLabJson triggerFilter,
        @Experimental @Nullable GitLabAiCatalogTriggerConditionsInput triggerConditions,
        @Experimental @Nullable GitLabJson triggerGoals,
        @Nullable String pinnedVersion) {
    public GitLabAiCatalogItemConsumerBulkCreateInput {
        requireNonNull(itemId, "itemId");
        projectIds = ListUtils.copyOf(projectIds, "projectIds");
        triggerTypes = ListUtils.copy(triggerTypes);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("itemId", itemId)
                .value("projectIds", projectIds)
                .value("triggerTypes", triggerTypes)
                .value("triggerFilter", triggerFilter)
                .value("triggerConditions", triggerConditions, GitLabAiCatalogTriggerConditionsInput::toVariable)
                .value("triggerGoals", triggerGoals)
                .value("pinnedVersion", pinnedVersion)
                .build();
    }
}
