package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryRoleRevocationInput(String assigneeId, String resourceId) {
    public GitLabArtifactRegistryRoleRevocationInput {
        requireNonNull(assigneeId, "assigneeId");
        requireNonNull(resourceId, "resourceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeId", assigneeId)
                .value("resourceId", resourceId)
                .build();
    }
}
