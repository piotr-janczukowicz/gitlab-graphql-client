package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabCurrentUserUserAchievementsFilterBuilder() {}

    public static GitLabCurrentUserUserAchievementsFilterBuilder builder() {
        return new GitLabCurrentUserUserAchievementsFilterBuilder();
    }

    public static GitLabCurrentUserUserAchievementsFilterBuilder builder(final GitLabCurrentUserUserAchievementsFilter from) {
        return new GitLabCurrentUserUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabCurrentUserUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabCurrentUserUserAchievementsFilter build() {
        return new GitLabCurrentUserUserAchievementsFilter(includeHidden);
    }
}
