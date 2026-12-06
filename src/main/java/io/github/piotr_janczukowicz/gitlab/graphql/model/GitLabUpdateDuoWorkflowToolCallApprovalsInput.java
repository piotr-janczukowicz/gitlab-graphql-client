package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateDuoWorkflowToolCallApprovalsInput(
        @Nullable String clientMutationId,
        String workflowId,
        String toolName,
        @Nullable GitLabJson toolCallArgs,
        @Nullable String pattern,
        @Experimental @Nullable GitLabDuoWorkflowToolCallApprovalSource approvalSource) {
    public GitLabUpdateDuoWorkflowToolCallApprovalsInput {
        requireNonNull(workflowId, "workflowId");
        requireNonNull(toolName, "toolName");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("workflowId", workflowId)
                .value("toolName", toolName)
                .value("toolCallArgs", toolCallArgs)
                .value("pattern", pattern)
                .value("approvalSource", approvalSource, GitLabDuoWorkflowToolCallApprovalSource::value)
                .build();
    }
}
