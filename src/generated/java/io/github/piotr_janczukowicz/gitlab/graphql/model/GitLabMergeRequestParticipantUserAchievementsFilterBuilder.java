package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantUserAchievementsFilterBuilder {

    private Boolean includeHidden;

    private GitLabMergeRequestParticipantUserAchievementsFilterBuilder() {}

    public static GitLabMergeRequestParticipantUserAchievementsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantUserAchievementsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantUserAchievementsFilterBuilder builder(final GitLabMergeRequestParticipantUserAchievementsFilter from) {
        return new GitLabMergeRequestParticipantUserAchievementsFilterBuilder()
                .includeHidden(from.includeHidden());
    }

    public GitLabMergeRequestParticipantUserAchievementsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabMergeRequestParticipantUserAchievementsFilter build() {
        return new GitLabMergeRequestParticipantUserAchievementsFilter(includeHidden);
    }
}
