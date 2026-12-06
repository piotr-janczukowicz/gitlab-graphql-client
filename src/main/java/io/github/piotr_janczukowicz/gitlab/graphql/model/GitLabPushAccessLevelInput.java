package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPushAccessLevelInput(
        @Nullable Integer accessLevel,
        @Nullable String userId,
        @Nullable String groupId,
        @Nullable String memberRoleId,
        @Nullable String deployKeyId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("accessLevel", accessLevel)
                .value("userId", userId)
                .value("groupId", groupId)
                .value("memberRoleId", memberRoleId)
                .value("deployKeyId", deployKeyId)
                .build();
    }
}
