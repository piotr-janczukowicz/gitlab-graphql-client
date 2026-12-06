package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateTestCaseInput(
        @Nullable String clientMutationId,
        String title,
        @Nullable String description,
        @Nullable List<String> labelIds,
        String projectPath,
        @Nullable Boolean confidential) {
    public GitLabCreateTestCaseInput {
        requireNonNull(title, "title");
        labelIds = ListUtils.copy(labelIds);
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("title", title)
                .value("description", description)
                .value("labelIds", labelIds)
                .value("projectPath", projectPath)
                .value("confidential", confidential)
                .build();
    }
}
