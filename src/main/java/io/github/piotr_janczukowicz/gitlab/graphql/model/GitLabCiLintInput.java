package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCiLintInput(
        @Nullable String clientMutationId,
        String projectPath,
        String content,
        @Nullable String ref,
        @Nullable Boolean dryRun) {
    public GitLabCiLintInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(content, "content");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("content", content)
                .value("ref", ref)
                .value("dryRun", dryRun)
                .build();
    }
}
