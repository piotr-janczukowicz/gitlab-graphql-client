package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiAdditionalContextInput(
        String id,
        GitLabAiAdditionalContextCategory category,
        String content,
        @Nullable GitLabJson metadata) {
    public GitLabAiAdditionalContextInput {
        requireNonNull(id, "id");
        requireNonNull(category, "category");
        requireNonNull(content, "content");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("category", category, GitLabAiAdditionalContextCategory::value)
                .value("content", content)
                .value("metadata", metadata)
                .build();
    }
}
