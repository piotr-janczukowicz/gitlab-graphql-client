package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIssueSetCrmContactsInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> contactIds,
        @Nullable GitLabMutationOperationMode operationMode) {
    public GitLabIssueSetCrmContactsInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        contactIds = ListUtils.copyOf(contactIds, "contactIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("contactIds", contactIds)
                .value("operationMode", operationMode, GitLabMutationOperationMode::value)
                .build();
    }
}
