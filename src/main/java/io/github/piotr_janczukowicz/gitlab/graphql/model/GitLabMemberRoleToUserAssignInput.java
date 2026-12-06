package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMemberRoleToUserAssignInput(
        @Nullable String clientMutationId,
        String userId,
        @Nullable OptionalNull<String> memberRoleId) {
    public GitLabMemberRoleToUserAssignInput {
        requireNonNull(userId, "userId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("userId", userId)
                .clearable("memberRoleId", memberRoleId)
                .build();
    }
}
