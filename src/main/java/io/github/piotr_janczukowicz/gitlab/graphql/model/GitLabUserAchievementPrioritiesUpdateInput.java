package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUserAchievementPrioritiesUpdateInput(
        @Nullable String clientMutationId, List<String> userAchievementIds) {
    public GitLabUserAchievementPrioritiesUpdateInput {
        userAchievementIds = ListUtils.copyOf(userAchievementIds, "userAchievementIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("userAchievementIds", userAchievementIds)
                .build();
    }
}
