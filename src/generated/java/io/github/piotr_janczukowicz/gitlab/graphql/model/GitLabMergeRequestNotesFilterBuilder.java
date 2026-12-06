package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabMergeRequestNotesFilterBuilder() {}

    public static GitLabMergeRequestNotesFilterBuilder builder() {
        return new GitLabMergeRequestNotesFilterBuilder();
    }

    public static GitLabMergeRequestNotesFilterBuilder builder(final GitLabMergeRequestNotesFilter from) {
        return new GitLabMergeRequestNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabMergeRequestNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabMergeRequestNotesFilter build() {
        return new GitLabMergeRequestNotesFilter(filter);
    }
}
