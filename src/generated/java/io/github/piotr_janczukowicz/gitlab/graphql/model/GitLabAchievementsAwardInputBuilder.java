package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAchievementsAwardInputBuilder {

    private String clientMutationId;
    private String achievementId;
    private String userId;
    private String awardMessage;

    private GitLabAchievementsAwardInputBuilder() {}

    public static GitLabAchievementsAwardInputBuilder builder() {
        return new GitLabAchievementsAwardInputBuilder();
    }

    public static GitLabAchievementsAwardInputBuilder builder(final GitLabAchievementsAwardInput from) {
        return new GitLabAchievementsAwardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .achievementId(from.achievementId())
                .userId(from.userId())
                .awardMessage(from.awardMessage());
    }

    public GitLabAchievementsAwardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAchievementsAwardInputBuilder achievementId(final String achievementId) {
        this.achievementId = achievementId;
        return this;
    }

    public GitLabAchievementsAwardInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabAchievementsAwardInputBuilder awardMessage(final String awardMessage) {
        this.awardMessage = awardMessage;
        return this;
    }

    public GitLabAchievementsAwardInput build() {
        return new GitLabAchievementsAwardInput(clientMutationId, achievementId, userId, awardMessage);
    }
}
