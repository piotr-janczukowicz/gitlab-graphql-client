package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabMergeRequestAssigneeUserAchievementsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeUserAchievementsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeUserAchievementsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeUserAchievementsFilterBuilder builder(final GitLabMergeRequestAssigneeUserAchievementsFilter from) {
        return new GitLabMergeRequestAssigneeUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabMergeRequestAssigneeUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabMergeRequestAssigneeUserAchievementsFilter build() {
        return new GitLabMergeRequestAssigneeUserAchievementsFilter(includeHidden);
    }
}
