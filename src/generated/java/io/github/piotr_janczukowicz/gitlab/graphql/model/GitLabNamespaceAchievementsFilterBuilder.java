package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNamespaceAchievementsFilterBuilder {

    private List<String> ids;

    private GitLabNamespaceAchievementsFilterBuilder() {}

    public static GitLabNamespaceAchievementsFilterBuilder builder() {
        return new GitLabNamespaceAchievementsFilterBuilder();
    }

    public static GitLabNamespaceAchievementsFilterBuilder builder(final GitLabNamespaceAchievementsFilter from) {
        return new GitLabNamespaceAchievementsFilterBuilder()
                .ids(from.ids());
    }

    public GitLabNamespaceAchievementsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabNamespaceAchievementsFilter build() {
        return new GitLabNamespaceAchievementsFilter(ids);
    }
}
