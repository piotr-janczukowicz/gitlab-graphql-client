package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAddOnUserEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabAddOnUserEventsFilterBuilder() {}

    public static GitLabAddOnUserEventsFilterBuilder builder() {
        return new GitLabAddOnUserEventsFilterBuilder();
    }

    public static GitLabAddOnUserEventsFilterBuilder builder(final GitLabAddOnUserEventsFilter from) {
        return new GitLabAddOnUserEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabAddOnUserEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabAddOnUserEventsFilter build() {
        return new GitLabAddOnUserEventsFilter(filter);
    }
}
