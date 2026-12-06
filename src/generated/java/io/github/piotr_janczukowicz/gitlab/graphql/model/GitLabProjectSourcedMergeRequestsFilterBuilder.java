package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSourcedMergeRequestsFilterBuilder {

    private GitLabMergeRequestState state;

    private GitLabProjectSourcedMergeRequestsFilterBuilder() {}

    public static GitLabProjectSourcedMergeRequestsFilterBuilder builder() {
        return new GitLabProjectSourcedMergeRequestsFilterBuilder();
    }

    public static GitLabProjectSourcedMergeRequestsFilterBuilder builder(final GitLabProjectSourcedMergeRequestsFilter from) {
        return new GitLabProjectSourcedMergeRequestsFilterBuilder()
                .state(from.state());
    }

    public GitLabProjectSourcedMergeRequestsFilterBuilder state(final GitLabMergeRequestState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectSourcedMergeRequestsFilter build() {
        return new GitLabProjectSourcedMergeRequestsFilter(state);
    }
}
