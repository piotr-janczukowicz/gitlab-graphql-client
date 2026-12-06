package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardEpicNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabBoardEpicNotesFilterBuilder() {}

    public static GitLabBoardEpicNotesFilterBuilder builder() {
        return new GitLabBoardEpicNotesFilterBuilder();
    }

    public static GitLabBoardEpicNotesFilterBuilder builder(final GitLabBoardEpicNotesFilter from) {
        return new GitLabBoardEpicNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabBoardEpicNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabBoardEpicNotesFilter build() {
        return new GitLabBoardEpicNotesFilter(filter);
    }
}
