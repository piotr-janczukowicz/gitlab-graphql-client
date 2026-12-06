package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAutocompletedUserEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabAutocompletedUserEventsFilterBuilder() {}

    public static GitLabAutocompletedUserEventsFilterBuilder builder() {
        return new GitLabAutocompletedUserEventsFilterBuilder();
    }

    public static GitLabAutocompletedUserEventsFilterBuilder builder(final GitLabAutocompletedUserEventsFilter from) {
        return new GitLabAutocompletedUserEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabAutocompletedUserEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabAutocompletedUserEventsFilter build() {
        return new GitLabAutocompletedUserEventsFilter(filter);
    }
}
