package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateSnippetInput(
        @Nullable String clientMutationId,
        String title,
        @Nullable String description,
        GitLabVisibilityLevelsEnum visibilityLevel,
        @Nullable String projectPath,
        @Nullable List<String> uploadedFiles,
        @Nullable List<GitLabSnippetBlobActionInputType> blobActions) {
    public GitLabCreateSnippetInput {
        requireNonNull(title, "title");
        requireNonNull(visibilityLevel, "visibilityLevel");
        uploadedFiles = ListUtils.copy(uploadedFiles);
        blobActions = ListUtils.copy(blobActions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("title", title)
                .value("description", description)
                .value("visibilityLevel", visibilityLevel, GitLabVisibilityLevelsEnum::value)
                .value("projectPath", projectPath)
                .value("uploadedFiles", uploadedFiles)
                .values("blobActions", blobActions, GitLabSnippetBlobActionInputType::toVariable)
                .build();
    }
}
