package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupAchievementsFilterBuilder {

    private List<String> ids;

    private GitLabGroupAchievementsFilterBuilder() {}

    public static GitLabGroupAchievementsFilterBuilder builder() {
        return new GitLabGroupAchievementsFilterBuilder();
    }

    public static GitLabGroupAchievementsFilterBuilder builder(final GitLabGroupAchievementsFilter from) {
        return new GitLabGroupAchievementsFilterBuilder()
                .ids(from.ids());
    }

    public GitLabGroupAchievementsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupAchievementsFilter build() {
        return new GitLabGroupAchievementsFilter(ids);
    }
}
