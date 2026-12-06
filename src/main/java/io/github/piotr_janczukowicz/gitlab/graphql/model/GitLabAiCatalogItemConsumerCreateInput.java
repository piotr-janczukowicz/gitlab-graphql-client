package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogItemConsumerCreateInput(
        @Nullable String clientMutationId,
        String itemId,
        GitLabItemConsumerTargetInput target,
        @Nullable List<String> triggerTypes,
        @Deprecated(since = "19.3") @Nullable GitLabJson triggerFilter,
        @Experimental @Nullable GitLabAiCatalogTriggerConditionsInput triggerConditions,
        @Experimental @Nullable GitLabJson triggerGoals,
        @Nullable String parentItemConsumerId,
        @Nullable GitLabAiCatalogItemConsumerKind consumerKind,
        @Nullable Boolean replaceExistingDirectConfigurations,
        @Nullable String pinnedVersion) {
    public GitLabAiCatalogItemConsumerCreateInput {
        requireNonNull(itemId, "itemId");
        requireNonNull(target, "target");
        triggerTypes = ListUtils.copy(triggerTypes);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("itemId", itemId)
                .value("target", target, GitLabItemConsumerTargetInput::toVariable)
                .value("triggerTypes", triggerTypes)
                .value("triggerFilter", triggerFilter)
                .value("triggerConditions", triggerConditions, GitLabAiCatalogTriggerConditionsInput::toVariable)
                .value("triggerGoals", triggerGoals)
                .value("parentItemConsumerId", parentItemConsumerId)
                .value("consumerKind", consumerKind, GitLabAiCatalogItemConsumerKind::value)
                .value("replaceExistingDirectConfigurations", replaceExistingDirectConfigurations)
                .value("pinnedVersion", pinnedVersion)
                .build();
    }
}
