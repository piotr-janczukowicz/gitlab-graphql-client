package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDastProfilesFilterBuilder {

    private Boolean hasDastProfileSchedule;

    private GitLabProjectDastProfilesFilterBuilder() {}

    public static GitLabProjectDastProfilesFilterBuilder builder() {
        return new GitLabProjectDastProfilesFilterBuilder();
    }

    public static GitLabProjectDastProfilesFilterBuilder builder(final GitLabProjectDastProfilesFilter from) {
        return new GitLabProjectDastProfilesFilterBuilder()
                .hasDastProfileSchedule(from.hasDastProfileSchedule());
    }

    public GitLabProjectDastProfilesFilterBuilder hasDastProfileSchedule(final Boolean hasDastProfileSchedule) {
        this.hasDastProfileSchedule = hasDastProfileSchedule;
        return this;
    }

    public GitLabProjectDastProfilesFilter build() {
        return new GitLabProjectDastProfilesFilter(hasDastProfileSchedule);
    }
}
