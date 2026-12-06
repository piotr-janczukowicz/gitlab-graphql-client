package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabExportRequirementsInput(
        @Nullable String clientMutationId,
        @Nullable GitLabSort sort,
        @Nullable GitLabRequirementState state,
        @Nullable String search,
        @Nullable List<String> authorUsername,
        String projectPath,
        @Nullable List<String> selectedFields) {
    public GitLabExportRequirementsInput {
        authorUsername = ListUtils.copy(authorUsername);
        requireNonNull(projectPath, "projectPath");
        selectedFields = ListUtils.copy(selectedFields);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("sort", sort, GitLabSort::value)
                .value("state", state, GitLabRequirementState::value)
                .value("search", search)
                .value("authorUsername", authorUsername)
                .value("projectPath", projectPath)
                .value("selectedFields", selectedFields)
                .build();
    }
}
