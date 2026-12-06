package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabAchievementsCreateInputBuilder {

    private String clientMutationId;
    private String namespaceId;
    private String name;
    private Upload avatar;
    private String description;

    private GitLabAchievementsCreateInputBuilder() {}

    public static GitLabAchievementsCreateInputBuilder builder() {
        return new GitLabAchievementsCreateInputBuilder();
    }

    public static GitLabAchievementsCreateInputBuilder builder(final GitLabAchievementsCreateInput from) {
        return new GitLabAchievementsCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespaceId(from.namespaceId())
                .name(from.name())
                .avatar(from.avatar())
                .description(from.description());
    }

    public GitLabAchievementsCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAchievementsCreateInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAchievementsCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAchievementsCreateInputBuilder avatar(final Upload avatar) {
        this.avatar = avatar;
        return this;
    }

    public GitLabAchievementsCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAchievementsCreateInput build() {
        return new GitLabAchievementsCreateInput(clientMutationId, namespaceId, name, avatar, description);
    }
}
