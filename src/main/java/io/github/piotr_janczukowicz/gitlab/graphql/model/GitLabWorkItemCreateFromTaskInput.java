package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemCreateFromTaskInput(
        @Nullable String clientMutationId, String id, GitLabWorkItemConvertTaskInput workItemData) {
    public GitLabWorkItemCreateFromTaskInput {
        requireNonNull(id, "id");
        requireNonNull(workItemData, "workItemData");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("workItemData", workItemData, GitLabWorkItemConvertTaskInput::toVariable)
                .build();
    }
}
