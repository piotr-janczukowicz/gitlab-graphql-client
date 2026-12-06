package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicIssueNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabEpicIssueNotesFilterBuilder() {}

    public static GitLabEpicIssueNotesFilterBuilder builder() {
        return new GitLabEpicIssueNotesFilterBuilder();
    }

    public static GitLabEpicIssueNotesFilterBuilder builder(final GitLabEpicIssueNotesFilter from) {
        return new GitLabEpicIssueNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabEpicIssueNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabEpicIssueNotesFilter build() {
        return new GitLabEpicIssueNotesFilter(filter);
    }
}
