package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabMergeRequestAssigneeEventsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeEventsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeEventsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeEventsFilterBuilder builder(final GitLabMergeRequestAssigneeEventsFilter from) {
        return new GitLabMergeRequestAssigneeEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabMergeRequestAssigneeEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabMergeRequestAssigneeEventsFilter build() {
        return new GitLabMergeRequestAssigneeEventsFilter(filter);
    }
}
