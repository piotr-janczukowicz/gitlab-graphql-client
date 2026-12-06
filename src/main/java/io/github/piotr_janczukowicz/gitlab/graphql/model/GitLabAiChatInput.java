package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiChatInput(
        @Nullable String resourceId,
        @Nullable String namespaceId,
        String content,
        @Nullable GitLabAiCurrentFileInput currentFile,
        @Nullable List<GitLabAiAdditionalContextInput> additionalContext) {
    public GitLabAiChatInput {
        requireNonNull(content, "content");
        additionalContext = ListUtils.copy(additionalContext);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("resourceId", resourceId)
                .value("namespaceId", namespaceId)
                .value("content", content)
                .value("currentFile", currentFile, GitLabAiCurrentFileInput::toVariable)
                .values("additionalContext", additionalContext, GitLabAiAdditionalContextInput::toVariable)
                .build();
    }
}
