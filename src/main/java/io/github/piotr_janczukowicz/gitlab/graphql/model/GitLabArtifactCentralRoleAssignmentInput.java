package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactCentralRoleAssignmentInput(
        String assigneeId, String resourceId, GitLabArtifactCentralRole role) {
    public GitLabArtifactCentralRoleAssignmentInput {
        requireNonNull(assigneeId, "assigneeId");
        requireNonNull(resourceId, "resourceId");
        requireNonNull(role, "role");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeId", assigneeId)
                .value("resourceId", resourceId)
                .value("role", role, GitLabArtifactCentralRole::value)
                .build();
    }
}
