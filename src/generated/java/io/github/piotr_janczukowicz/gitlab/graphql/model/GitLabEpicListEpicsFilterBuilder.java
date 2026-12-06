package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicListEpicsFilterBuilder {

    private GitLabEpicFilters filters;

    private GitLabEpicListEpicsFilterBuilder() {}

    public static GitLabEpicListEpicsFilterBuilder builder() {
        return new GitLabEpicListEpicsFilterBuilder();
    }

    public static GitLabEpicListEpicsFilterBuilder builder(final GitLabEpicListEpicsFilter from) {
        return new GitLabEpicListEpicsFilterBuilder()
                .filters(from.filters());
    }

    public GitLabEpicListEpicsFilterBuilder filters(final GitLabEpicFilters filters) {
        this.filters = filters;
        return this;
    }

    public GitLabEpicListEpicsFilter build() {
        return new GitLabEpicListEpicsFilter(filters);
    }
}
