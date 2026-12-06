package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabMergeRequestAuthorUserAchievementsFilterBuilder() {}

    public static GitLabMergeRequestAuthorUserAchievementsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorUserAchievementsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorUserAchievementsFilterBuilder builder(final GitLabMergeRequestAuthorUserAchievementsFilter from) {
        return new GitLabMergeRequestAuthorUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabMergeRequestAuthorUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabMergeRequestAuthorUserAchievementsFilter build() {
        return new GitLabMergeRequestAuthorUserAchievementsFilter(includeHidden);
    }
}
