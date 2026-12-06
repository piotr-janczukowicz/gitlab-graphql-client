package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Upload;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAchievementsUpdateInput(
        @Nullable String clientMutationId,
        String achievementId,
        @Nullable String name,
        @Nullable Upload avatar,
        @Nullable String description) {
    public GitLabAchievementsUpdateInput {
        requireNonNull(achievementId, "achievementId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("achievementId", achievementId)
                .value("name", name)
                .value("avatar", avatar)
                .value("description", description)
                .build();
    }
}
