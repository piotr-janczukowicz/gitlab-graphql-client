package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabVulnerabilitiesDismissInput(
        @Nullable String clientMutationId,
        List<String> vulnerabilityIds,
        @Nullable String comment,
        @Nullable GitLabVulnerabilityDismissalReason dismissalReason) {
    public GitLabVulnerabilitiesDismissInput {
        vulnerabilityIds = ListUtils.copyOf(vulnerabilityIds, "vulnerabilityIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("vulnerabilityIds", vulnerabilityIds)
                .value("comment", comment)
                .value("dismissalReason", dismissalReason, GitLabVulnerabilityDismissalReason::value)
                .build();
    }
}
