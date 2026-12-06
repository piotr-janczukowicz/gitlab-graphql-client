package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDastProfileFilterBuilder {

    private Boolean hasDastProfileSchedule;

    private GitLabProjectDastProfileFilterBuilder() {}

    public static GitLabProjectDastProfileFilterBuilder builder() {
        return new GitLabProjectDastProfileFilterBuilder();
    }

    public static GitLabProjectDastProfileFilterBuilder builder(final GitLabProjectDastProfileFilter from) {
        return new GitLabProjectDastProfileFilterBuilder()
                .hasDastProfileSchedule(from.hasDastProfileSchedule());
    }

    public GitLabProjectDastProfileFilterBuilder hasDastProfileSchedule(final Boolean hasDastProfileSchedule) {
        this.hasDastProfileSchedule = hasDastProfileSchedule;
        return this;
    }

    public GitLabProjectDastProfileFilter build() {
        return new GitLabProjectDastProfileFilter(hasDastProfileSchedule);
    }
}
