package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCommitNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabCommitNotesFilterBuilder() {}

    public static GitLabCommitNotesFilterBuilder builder() {
        return new GitLabCommitNotesFilterBuilder();
    }

    public static GitLabCommitNotesFilterBuilder builder(final GitLabCommitNotesFilter from) {
        return new GitLabCommitNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabCommitNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabCommitNotesFilter build() {
        return new GitLabCommitNotesFilter(filter);
    }
}
