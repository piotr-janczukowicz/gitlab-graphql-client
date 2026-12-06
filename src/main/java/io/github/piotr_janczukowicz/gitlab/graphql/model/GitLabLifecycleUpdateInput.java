package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabLifecycleUpdateInput(
        @Nullable String clientMutationId,
        String namespacePath,
        String id,
        @Nullable String name,
        @Nullable List<GitLabWorkItemStatusInput> statuses,
        @Nullable Integer defaultOpenStatusIndex,
        @Nullable Integer defaultClosedStatusIndex,
        @Nullable Integer defaultDuplicateStatusIndex,
        @Nullable List<GitLabStatusMappingInput> statusMappings) {
    public GitLabLifecycleUpdateInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(id, "id");
        statuses = ListUtils.copy(statuses);
        statusMappings = ListUtils.copy(statusMappings);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("id", id)
                .value("name", name)
                .values("statuses", statuses, GitLabWorkItemStatusInput::toVariable)
                .value("defaultOpenStatusIndex", defaultOpenStatusIndex)
                .value("defaultClosedStatusIndex", defaultClosedStatusIndex)
                .value("defaultDuplicateStatusIndex", defaultDuplicateStatusIndex)
                .values("statusMappings", statusMappings, GitLabStatusMappingInput::toVariable)
                .build();
    }
}
