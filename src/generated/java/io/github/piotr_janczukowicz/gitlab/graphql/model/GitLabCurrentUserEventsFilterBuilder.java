package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabCurrentUserEventsFilterBuilder() {}

    public static GitLabCurrentUserEventsFilterBuilder builder() {
        return new GitLabCurrentUserEventsFilterBuilder();
    }

    public static GitLabCurrentUserEventsFilterBuilder builder(final GitLabCurrentUserEventsFilter from) {
        return new GitLabCurrentUserEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabCurrentUserEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabCurrentUserEventsFilter build() {
        return new GitLabCurrentUserEventsFilter(filter);
    }
}
