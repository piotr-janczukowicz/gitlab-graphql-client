package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallRotationDestroyInput(
        @Nullable String clientMutationId, String projectPath, String scheduleIid, String id) {
    public GitLabOncallRotationDestroyInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(scheduleIid, "scheduleIid");
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("scheduleIid", scheduleIid)
                .value("id", id)
                .build();
    }
}
