package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIssueLinkAlertsInput(
        @Nullable String clientMutationId, String projectPath, String iid, List<String> alertReferences) {
    public GitLabIssueLinkAlertsInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        alertReferences = ListUtils.copyOf(alertReferences, "alertReferences");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("alertReferences", alertReferences)
                .build();
    }
}
