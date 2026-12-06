package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabJiraImportStartInput(
        @Nullable String clientMutationId,
        String jiraProjectKey,
        @Deprecated(since = "17.4") @Nullable String jiraProjectName,
        String projectPath,
        @Nullable List<GitLabJiraUsersMappingInputType> usersMapping) {
    public GitLabJiraImportStartInput {
        requireNonNull(jiraProjectKey, "jiraProjectKey");
        requireNonNull(projectPath, "projectPath");
        usersMapping = ListUtils.copy(usersMapping);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("jiraProjectKey", jiraProjectKey)
                .value("jiraProjectName", jiraProjectName)
                .value("projectPath", projectPath)
                .values("usersMapping", usersMapping, GitLabJiraUsersMappingInputType::toVariable)
                .build();
    }
}
