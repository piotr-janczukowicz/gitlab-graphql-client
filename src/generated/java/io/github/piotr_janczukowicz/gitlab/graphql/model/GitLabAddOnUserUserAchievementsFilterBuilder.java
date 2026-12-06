package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddOnUserUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabAddOnUserUserAchievementsFilterBuilder() {}

    public static GitLabAddOnUserUserAchievementsFilterBuilder builder() {
        return new GitLabAddOnUserUserAchievementsFilterBuilder();
    }

    public static GitLabAddOnUserUserAchievementsFilterBuilder builder(final GitLabAddOnUserUserAchievementsFilter from) {
        return new GitLabAddOnUserUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabAddOnUserUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabAddOnUserUserAchievementsFilter build() {
        return new GitLabAddOnUserUserAchievementsFilter(includeHidden);
    }
}
