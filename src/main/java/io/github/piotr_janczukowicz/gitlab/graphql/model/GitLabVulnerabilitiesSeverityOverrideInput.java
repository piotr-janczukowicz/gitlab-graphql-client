package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabVulnerabilitiesSeverityOverrideInput(
        @Nullable String clientMutationId,
        List<String> vulnerabilityIds,
        GitLabVulnerabilitySeverity severity,
        String comment) {
    public GitLabVulnerabilitiesSeverityOverrideInput {
        vulnerabilityIds = ListUtils.copyOf(vulnerabilityIds, "vulnerabilityIds");
        requireNonNull(severity, "severity");
        requireNonNull(comment, "comment");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("vulnerabilityIds", vulnerabilityIds)
                .value("severity", severity, GitLabVulnerabilitySeverity::value)
                .value("comment", comment)
                .build();
    }
}
