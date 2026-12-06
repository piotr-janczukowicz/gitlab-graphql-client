package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabReleaseUpdateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String tagName,
        @Nullable String name,
        @Nullable String description,
        @Nullable Instant releasedAt,
        @Nullable List<String> milestones) {
    public GitLabReleaseUpdateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(tagName, "tagName");
        milestones = ListUtils.copy(milestones);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("tagName", tagName)
                .value("name", name)
                .value("description", description)
                .value("releasedAt", releasedAt, Object::toString)
                .value("milestones", milestones)
                .build();
    }
}
