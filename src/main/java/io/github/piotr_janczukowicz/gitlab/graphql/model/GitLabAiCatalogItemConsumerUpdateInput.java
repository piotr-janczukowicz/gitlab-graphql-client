package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogItemConsumerUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Deprecated(since = "19.0") @Nullable String pinnedVersionPrefix,
        @Nullable String pinnedVersion,
        @Nullable String serviceAccountId,
        @Nullable List<String> triggerTypes,
        @Experimental @Nullable List<GitLabAiCatalogItemConsumerVariableInput> variables) {
    public GitLabAiCatalogItemConsumerUpdateInput {
        requireNonNull(id, "id");
        triggerTypes = ListUtils.copy(triggerTypes);
        variables = ListUtils.copy(variables);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("pinnedVersionPrefix", pinnedVersionPrefix)
                .value("pinnedVersion", pinnedVersion)
                .value("serviceAccountId", serviceAccountId)
                .value("triggerTypes", triggerTypes)
                .values("variables", variables, GitLabAiCatalogItemConsumerVariableInput::toVariable)
                .build();
    }
}
