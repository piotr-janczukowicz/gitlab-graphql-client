package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiProjectMemorySaveInput(
        @Nullable String clientMutationId,
        String projectPath,
        String summary,
        String content,
        @Nullable List<String> replaces) {
    public GitLabAiProjectMemorySaveInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(summary, "summary");
        requireNonNull(content, "content");
        replaces = ListUtils.copy(replaces);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("summary", summary)
                .value("content", content)
                .value("replaces", replaces)
                .build();
    }
}
