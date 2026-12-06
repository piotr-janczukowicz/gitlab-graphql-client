package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabLifecycleCreateInput(
        @Nullable String clientMutationId,
        String namespacePath,
        String name,
        List<GitLabWorkItemStatusInput> statuses,
        Integer defaultOpenStatusIndex,
        Integer defaultClosedStatusIndex,
        Integer defaultDuplicateStatusIndex) {
    public GitLabLifecycleCreateInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(name, "name");
        statuses = ListUtils.copyOf(statuses, "statuses");
        requireNonNull(defaultOpenStatusIndex, "defaultOpenStatusIndex");
        requireNonNull(defaultClosedStatusIndex, "defaultClosedStatusIndex");
        requireNonNull(defaultDuplicateStatusIndex, "defaultDuplicateStatusIndex");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("name", name)
                .values("statuses", statuses, GitLabWorkItemStatusInput::toVariable)
                .value("defaultOpenStatusIndex", defaultOpenStatusIndex)
                .value("defaultClosedStatusIndex", defaultClosedStatusIndex)
                .value("defaultDuplicateStatusIndex", defaultDuplicateStatusIndex)
                .build();
    }
}
