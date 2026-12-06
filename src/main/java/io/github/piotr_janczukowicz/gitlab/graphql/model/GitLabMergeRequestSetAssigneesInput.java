package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestSetAssigneesInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> assigneeUsernames,
        @Nullable GitLabMutationOperationMode operationMode) {
    public GitLabMergeRequestSetAssigneesInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        assigneeUsernames = ListUtils.copyOf(assigneeUsernames, "assigneeUsernames");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("assigneeUsernames", assigneeUsernames)
                .value("operationMode", operationMode, GitLabMutationOperationMode::value)
                .build();
    }
}
