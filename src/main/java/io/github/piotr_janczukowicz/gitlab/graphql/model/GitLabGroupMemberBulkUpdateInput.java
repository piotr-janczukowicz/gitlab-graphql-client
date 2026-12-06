package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabGroupMemberBulkUpdateInput(
        @Nullable String clientMutationId,
        List<String> userIds,
        GitLabMemberAccessLevel accessLevel,
        @Nullable Instant expiresAt,
        String groupId) {
    public GitLabGroupMemberBulkUpdateInput {
        userIds = ListUtils.copyOf(userIds, "userIds");
        requireNonNull(accessLevel, "accessLevel");
        requireNonNull(groupId, "groupId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("userIds", userIds)
                .value("accessLevel", accessLevel, GitLabMemberAccessLevel::value)
                .value("expiresAt", expiresAt, Object::toString)
                .value("groupId", groupId)
                .build();
    }
}
