package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateSnippetInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String title,
        @Nullable String description,
        @Nullable GitLabVisibilityLevelsEnum visibilityLevel,
        @Nullable List<GitLabSnippetBlobActionInputType> blobActions) {
    public GitLabUpdateSnippetInput {
        requireNonNull(id, "id");
        blobActions = ListUtils.copy(blobActions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("title", title)
                .value("description", description)
                .value("visibilityLevel", visibilityLevel, GitLabVisibilityLevelsEnum::value)
                .values("blobActions", blobActions, GitLabSnippetBlobActionInputType::toVariable)
                .build();
    }
}
