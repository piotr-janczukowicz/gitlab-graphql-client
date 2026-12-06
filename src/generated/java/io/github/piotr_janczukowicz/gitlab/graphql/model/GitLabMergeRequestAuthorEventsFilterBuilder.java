package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabMergeRequestAuthorEventsFilterBuilder() {}

    public static GitLabMergeRequestAuthorEventsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorEventsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorEventsFilterBuilder builder(final GitLabMergeRequestAuthorEventsFilter from) {
        return new GitLabMergeRequestAuthorEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabMergeRequestAuthorEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabMergeRequestAuthorEventsFilter build() {
        return new GitLabMergeRequestAuthorEventsFilter(filter);
    }
}
