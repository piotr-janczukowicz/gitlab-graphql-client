package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabLifecycleAttachWorkItemTypeInput(
        @Nullable String clientMutationId,
        String namespacePath,
        String workItemTypeId,
        String lifecycleId,
        @Nullable List<GitLabStatusMappingInput> statusMappings) {
    public GitLabLifecycleAttachWorkItemTypeInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(workItemTypeId, "workItemTypeId");
        requireNonNull(lifecycleId, "lifecycleId");
        statusMappings = ListUtils.copy(statusMappings);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("workItemTypeId", workItemTypeId)
                .value("lifecycleId", lifecycleId)
                .values("statusMappings", statusMappings, GitLabStatusMappingInput::toVariable)
                .build();
    }
}
