package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUnlinkProjectComplianceViolationIssueInput(
        @Nullable String clientMutationId, String violationId, String projectPath, String issueIid) {
    public GitLabUnlinkProjectComplianceViolationIssueInput {
        requireNonNull(violationId, "violationId");
        requireNonNull(projectPath, "projectPath");
        requireNonNull(issueIid, "issueIid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("violationId", violationId)
                .value("projectPath", projectPath)
                .value("issueIid", issueIid)
                .build();
    }
}
