package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateRequirementInput(
        @Nullable String clientMutationId,
        @Nullable String title,
        @Nullable String description,
        String projectPath,
        @Nullable GitLabRequirementState state,
        @Deprecated(since = "15.8") @Nullable String iid,
        @Nullable String workItemIid,
        @Nullable GitLabTestReportState lastTestReportState) {
    public GitLabUpdateRequirementInput {
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("title", title)
                .value("description", description)
                .value("projectPath", projectPath)
                .value("state", state, GitLabRequirementState::value)
                .value("iid", iid)
                .value("workItemIid", workItemIid)
                .value("lastTestReportState", lastTestReportState, GitLabTestReportState::value)
                .build();
    }
}
