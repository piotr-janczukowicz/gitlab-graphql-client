package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserAchievementsDeleteInputBuilder {

    private String clientMutationId;
    private String userAchievementId;

    private GitLabUserAchievementsDeleteInputBuilder() {}

    public static GitLabUserAchievementsDeleteInputBuilder builder() {
        return new GitLabUserAchievementsDeleteInputBuilder();
    }

    public static GitLabUserAchievementsDeleteInputBuilder builder(final GitLabUserAchievementsDeleteInput from) {
        return new GitLabUserAchievementsDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userAchievementId(from.userAchievementId());
    }

    public GitLabUserAchievementsDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserAchievementsDeleteInputBuilder userAchievementId(final String userAchievementId) {
        this.userAchievementId = userAchievementId;
        return this;
    }

    public GitLabUserAchievementsDeleteInput build() {
        return new GitLabUserAchievementsDeleteInput(clientMutationId, userAchievementId);
    }
}
