package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserAchievementsUpdateInputBuilder {

    private String clientMutationId;
    private String userAchievementId;
    private Boolean showOnProfile;
    private String awardMessage;

    private GitLabUserAchievementsUpdateInputBuilder() {}

    public static GitLabUserAchievementsUpdateInputBuilder builder() {
        return new GitLabUserAchievementsUpdateInputBuilder();
    }

    public static GitLabUserAchievementsUpdateInputBuilder builder(final GitLabUserAchievementsUpdateInput from) {
        return new GitLabUserAchievementsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userAchievementId(from.userAchievementId())
                .showOnProfile(from.showOnProfile())
                .awardMessage(from.awardMessage());
    }

    public GitLabUserAchievementsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserAchievementsUpdateInputBuilder userAchievementId(final String userAchievementId) {
        this.userAchievementId = userAchievementId;
        return this;
    }

    public GitLabUserAchievementsUpdateInputBuilder showOnProfile(final Boolean showOnProfile) {
        this.showOnProfile = showOnProfile;
        return this;
    }

    public GitLabUserAchievementsUpdateInputBuilder awardMessage(final String awardMessage) {
        this.awardMessage = awardMessage;
        return this;
    }

    public GitLabUserAchievementsUpdateInput build() {
        return new GitLabUserAchievementsUpdateInput(clientMutationId, userAchievementId, showOnProfile, awardMessage);
    }
}
