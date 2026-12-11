package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityFindingSeverityOverrideInput(
        @Nullable String clientMutationId,
        String uuid,
        GitLabVulnerabilitySeverity severity,
        @Nullable String projectPath) {
    public GitLabSecurityFindingSeverityOverrideInput {
        requireNonNull(uuid, "uuid");
        requireNonNull(severity, "severity");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("uuid", uuid)
                .value("severity", severity, GitLabVulnerabilitySeverity::value)
                .value("projectPath", projectPath)
                .build();
    }
}
