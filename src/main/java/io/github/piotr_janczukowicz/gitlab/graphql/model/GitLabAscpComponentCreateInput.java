package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAscpComponentCreateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String title,
        String subDirectory,
        @Nullable String description,
        @Nullable String expectedUserBehavior,
        String scanId) {
    public GitLabAscpComponentCreateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(title, "title");
        requireNonNull(subDirectory, "subDirectory");
        requireNonNull(scanId, "scanId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("title", title)
                .value("subDirectory", subDirectory)
                .value("description", description)
                .value("expectedUserBehavior", expectedUserBehavior)
                .value("scanId", scanId)
                .build();
    }
}
