package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityAttributeProjectUpdateInput(
        @Nullable String clientMutationId,
        String projectId,
        @Nullable List<String> addAttributeIds,
        @Nullable List<String> removeAttributeIds) {
    public GitLabSecurityAttributeProjectUpdateInput {
        requireNonNull(projectId, "projectId");
        addAttributeIds = ListUtils.copy(addAttributeIds);
        removeAttributeIds = ListUtils.copy(removeAttributeIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("addAttributeIds", addAttributeIds)
                .value("removeAttributeIds", removeAttributeIds)
                .build();
    }
}
