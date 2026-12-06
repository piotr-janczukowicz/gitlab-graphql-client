package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabEpicNotesFilterBuilder() {}

    public static GitLabEpicNotesFilterBuilder builder() {
        return new GitLabEpicNotesFilterBuilder();
    }

    public static GitLabEpicNotesFilterBuilder builder(final GitLabEpicNotesFilter from) {
        return new GitLabEpicNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabEpicNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabEpicNotesFilter build() {
        return new GitLabEpicNotesFilter(filter);
    }
}
