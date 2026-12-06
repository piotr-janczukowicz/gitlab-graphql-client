package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateDuoWorkflowWebSearchInput(
        @Nullable String clientMutationId, String workflowId, Boolean webSearchEnabled) {
    public GitLabUpdateDuoWorkflowWebSearchInput {
        requireNonNull(workflowId, "workflowId");
        requireNonNull(webSearchEnabled, "webSearchEnabled");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("workflowId", workflowId)
                .value("webSearchEnabled", webSearchEnabled)
                .build();
    }
}
