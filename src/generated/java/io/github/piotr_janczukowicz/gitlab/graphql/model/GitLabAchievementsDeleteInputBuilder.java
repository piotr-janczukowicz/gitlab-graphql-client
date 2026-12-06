package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAchievementsDeleteInputBuilder {

    private String clientMutationId;
    private String achievementId;

    private GitLabAchievementsDeleteInputBuilder() {}

    public static GitLabAchievementsDeleteInputBuilder builder() {
        return new GitLabAchievementsDeleteInputBuilder();
    }

    public static GitLabAchievementsDeleteInputBuilder builder(final GitLabAchievementsDeleteInput from) {
        return new GitLabAchievementsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .achievementId(from.achievementId());
    }

    public GitLabAchievementsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAchievementsDeleteInputBuilder achievementId(final String achievementId) {
        this.achievementId = achievementId;
        return this;
    }

    public GitLabAchievementsDeleteInput build() {
        return new GitLabAchievementsDeleteInput(clientMutationId, achievementId);
    }
}
