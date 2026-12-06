package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabMergeRequestReviewerUserAchievementsFilterBuilder() {}

    public static GitLabMergeRequestReviewerUserAchievementsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerUserAchievementsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerUserAchievementsFilterBuilder builder(final GitLabMergeRequestReviewerUserAchievementsFilter from) {
        return new GitLabMergeRequestReviewerUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabMergeRequestReviewerUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabMergeRequestReviewerUserAchievementsFilter build() {
        return new GitLabMergeRequestReviewerUserAchievementsFilter(includeHidden);
    }
}
