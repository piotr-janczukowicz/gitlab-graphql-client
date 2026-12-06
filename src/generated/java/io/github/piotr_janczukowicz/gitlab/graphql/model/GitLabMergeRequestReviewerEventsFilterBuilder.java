package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabMergeRequestReviewerEventsFilterBuilder() {}

    public static GitLabMergeRequestReviewerEventsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerEventsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerEventsFilterBuilder builder(final GitLabMergeRequestReviewerEventsFilter from) {
        return new GitLabMergeRequestReviewerEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabMergeRequestReviewerEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabMergeRequestReviewerEventsFilter build() {
        return new GitLabMergeRequestReviewerEventsFilter(filter);
    }
}
