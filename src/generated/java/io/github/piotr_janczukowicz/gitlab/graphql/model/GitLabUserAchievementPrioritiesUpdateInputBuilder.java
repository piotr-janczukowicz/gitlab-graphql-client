package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserAchievementPrioritiesUpdateInputBuilder {

    private String clientMutationId;
    private List<String> userAchievementIds;

    private GitLabUserAchievementPrioritiesUpdateInputBuilder() {}

    public static GitLabUserAchievementPrioritiesUpdateInputBuilder builder() {
        return new GitLabUserAchievementPrioritiesUpdateInputBuilder();
    }

    public static GitLabUserAchievementPrioritiesUpdateInputBuilder builder(final GitLabUserAchievementPrioritiesUpdateInput from) {
        return new GitLabUserAchievementPrioritiesUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .userAchievementIds(from.userAchievementIds());
    }

    public GitLabUserAchievementPrioritiesUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUserAchievementPrioritiesUpdateInputBuilder userAchievementIds(final List<String> userAchievementIds) {
        this.userAchievementIds = userAchievementIds;
        return this;
    }

    public GitLabUserAchievementPrioritiesUpdateInput build() {
        return new GitLabUserAchievementPrioritiesUpdateInput(clientMutationId, userAchievementIds);
    }
}
