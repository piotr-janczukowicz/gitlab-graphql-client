package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserAchievementsUpdateInput(
        @Nullable String clientMutationId,
        String userAchievementId,
        @Nullable Boolean showOnProfile,
        @Nullable String awardMessage) {
    public GitLabUserAchievementsUpdateInput {
        requireNonNull(userAchievementId, "userAchievementId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("userAchievementId", userAchievementId)
                .value("showOnProfile", showOnProfile)
                .value("awardMessage", awardMessage)
                .build();
    }
}
