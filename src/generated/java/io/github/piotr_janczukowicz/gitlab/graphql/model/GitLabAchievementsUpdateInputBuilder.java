package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabAchievementsUpdateInputBuilder {

    private String clientMutationId;
    private String achievementId;
    private String name;
    private Upload avatar;
    private String description;

    private GitLabAchievementsUpdateInputBuilder() {}

    public static GitLabAchievementsUpdateInputBuilder builder() {
        return new GitLabAchievementsUpdateInputBuilder();
    }

    public static GitLabAchievementsUpdateInputBuilder builder(final GitLabAchievementsUpdateInput from) {
        return new GitLabAchievementsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .achievementId(from.achievementId())
                .name(from.name())
                .avatar(from.avatar())
                .description(from.description());
    }

    public GitLabAchievementsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAchievementsUpdateInputBuilder achievementId(final String achievementId) {
        this.achievementId = achievementId;
        return this;
    }

    public GitLabAchievementsUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAchievementsUpdateInputBuilder avatar(final Upload avatar) {
        this.avatar = avatar;
        return this;
    }

    public GitLabAchievementsUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAchievementsUpdateInput build() {
        return new GitLabAchievementsUpdateInput(clientMutationId, achievementId, name, avatar, description);
    }
}
