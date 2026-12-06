package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestSetLabelsInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> labelIds,
        @Nullable GitLabMutationOperationMode operationMode) {
    public GitLabMergeRequestSetLabelsInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        labelIds = ListUtils.copyOf(labelIds, "labelIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("labelIds", labelIds)
                .value("operationMode", operationMode, GitLabMutationOperationMode::value)
                .build();
    }
}
