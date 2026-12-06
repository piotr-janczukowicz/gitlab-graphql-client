package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabAutocompletedUserUserAchievementsFilterBuilder() {}

    public static GitLabAutocompletedUserUserAchievementsFilterBuilder builder() {
        return new GitLabAutocompletedUserUserAchievementsFilterBuilder();
    }

    public static GitLabAutocompletedUserUserAchievementsFilterBuilder builder(final GitLabAutocompletedUserUserAchievementsFilter from) {
        return new GitLabAutocompletedUserUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabAutocompletedUserUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabAutocompletedUserUserAchievementsFilter build() {
        return new GitLabAutocompletedUserUserAchievementsFilter(includeHidden);
    }
}
