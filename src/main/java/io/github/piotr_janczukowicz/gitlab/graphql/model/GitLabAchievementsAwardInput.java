package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAchievementsAwardInput(
        @Nullable String clientMutationId,
        String achievementId,
        String userId,
        @Nullable String awardMessage) {
    public GitLabAchievementsAwardInput {
        requireNonNull(achievementId, "achievementId");
        requireNonNull(userId, "userId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("achievementId", achievementId)
                .value("userId", userId)
                .value("awardMessage", awardMessage)
                .build();
    }
}
