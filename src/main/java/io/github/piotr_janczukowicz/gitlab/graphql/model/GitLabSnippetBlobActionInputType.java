package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSnippetBlobActionInputType(
        GitLabSnippetBlobActionEnum action,
        @Nullable String previousPath,
        String filePath,
        @Deprecated(since = "19.7") @Nullable String content,
        @Nullable Upload contentFile) {
    public GitLabSnippetBlobActionInputType {
        requireNonNull(action, "action");
        requireNonNull(filePath, "filePath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("action", action, GitLabSnippetBlobActionEnum::value)
                .value("previousPath", previousPath)
                .value("filePath", filePath)
                .value("content", content)
                .value("contentFile", contentFile)
                .build();
    }
}
