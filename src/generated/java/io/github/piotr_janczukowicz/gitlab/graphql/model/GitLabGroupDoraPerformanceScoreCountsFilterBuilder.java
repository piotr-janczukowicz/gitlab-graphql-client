package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupDoraPerformanceScoreCountsFilterBuilder {

    private GitLabDoraProjectFilterInput projectFilters;

    private GitLabGroupDoraPerformanceScoreCountsFilterBuilder() {}

    public static GitLabGroupDoraPerformanceScoreCountsFilterBuilder builder() {
        return new GitLabGroupDoraPerformanceScoreCountsFilterBuilder();
    }

    public static GitLabGroupDoraPerformanceScoreCountsFilterBuilder builder(final GitLabGroupDoraPerformanceScoreCountsFilter from) {
        return new GitLabGroupDoraPerformanceScoreCountsFilterBuilder()
                .projectFilters(from.projectFilters());
    }

    public GitLabGroupDoraPerformanceScoreCountsFilterBuilder projectFilters(final GitLabDoraProjectFilterInput projectFilters) {
        this.projectFilters = projectFilters;
        return this;
    }

    public GitLabGroupDoraPerformanceScoreCountsFilter build() {
        return new GitLabGroupDoraPerformanceScoreCountsFilter(projectFilters);
    }
}
