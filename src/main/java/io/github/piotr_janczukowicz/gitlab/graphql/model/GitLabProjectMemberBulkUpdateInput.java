package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectMemberBulkUpdateInput(
        @Nullable String clientMutationId,
        List<String> userIds,
        GitLabMemberAccessLevel accessLevel,
        @Nullable Instant expiresAt,
        String projectId) {
    public GitLabProjectMemberBulkUpdateInput {
        userIds = ListUtils.copyOf(userIds, "userIds");
        requireNonNull(accessLevel, "accessLevel");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("userIds", userIds)
                .value("accessLevel", accessLevel, GitLabMemberAccessLevel::value)
                .value("expiresAt", expiresAt, Object::toString)
                .value("projectId", projectId)
                .build();
    }
}
