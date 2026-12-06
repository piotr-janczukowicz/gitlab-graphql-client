package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAchievementsRevokeInputBuilder {

    private String clientMutationId;
    private String userAchievementId;

    private GitLabAchievementsRevokeInputBuilder() {}

    public static GitLabAchievementsRevokeInputBuilder builder() {
        return new GitLabAchievementsRevokeInputBuilder();
    }

    public static GitLabAchievementsRevokeInputBuilder builder(final GitLabAchievementsRevokeInput from) {
        return new GitLabAchievementsRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userAchievementId(from.userAchievementId());
    }

    public GitLabAchievementsRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAchievementsRevokeInputBuilder userAchievementId(final String userAchievementId) {
        this.userAchievementId = userAchievementId;
        return this;
    }

    public GitLabAchievementsRevokeInput build() {
        return new GitLabAchievementsRevokeInput(clientMutationId, userAchievementId);
    }
}
