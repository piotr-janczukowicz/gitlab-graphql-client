package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabUserCoreUserAchievementsFilterBuilder() {}

    public static GitLabUserCoreUserAchievementsFilterBuilder builder() {
        return new GitLabUserCoreUserAchievementsFilterBuilder();
    }

    public static GitLabUserCoreUserAchievementsFilterBuilder builder(final GitLabUserCoreUserAchievementsFilter from) {
        return new GitLabUserCoreUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabUserCoreUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabUserCoreUserAchievementsFilter build() {
        return new GitLabUserCoreUserAchievementsFilter(includeHidden);
    }
}
