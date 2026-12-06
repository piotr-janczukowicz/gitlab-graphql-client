package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssueNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabIssueNotesFilterBuilder() {}

    public static GitLabIssueNotesFilterBuilder builder() {
        return new GitLabIssueNotesFilterBuilder();
    }

    public static GitLabIssueNotesFilterBuilder builder(final GitLabIssueNotesFilter from) {
        return new GitLabIssueNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabIssueNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabIssueNotesFilter build() {
        return new GitLabIssueNotesFilter(filter);
    }
}
