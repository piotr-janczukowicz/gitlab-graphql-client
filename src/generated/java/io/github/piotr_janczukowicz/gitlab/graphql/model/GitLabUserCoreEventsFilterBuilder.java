package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserCoreEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabUserCoreEventsFilterBuilder() {}

    public static GitLabUserCoreEventsFilterBuilder builder() {
        return new GitLabUserCoreEventsFilterBuilder();
    }

    public static GitLabUserCoreEventsFilterBuilder builder(final GitLabUserCoreEventsFilter from) {
        return new GitLabUserCoreEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabUserCoreEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabUserCoreEventsFilter build() {
        return new GitLabUserCoreEventsFilter(filter);
    }
}
