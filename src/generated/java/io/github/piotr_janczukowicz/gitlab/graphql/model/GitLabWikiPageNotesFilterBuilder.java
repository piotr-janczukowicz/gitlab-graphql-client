package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiPageNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabWikiPageNotesFilterBuilder() {}

    public static GitLabWikiPageNotesFilterBuilder builder() {
        return new GitLabWikiPageNotesFilterBuilder();
    }

    public static GitLabWikiPageNotesFilterBuilder builder(final GitLabWikiPageNotesFilter from) {
        return new GitLabWikiPageNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabWikiPageNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabWikiPageNotesFilter build() {
        return new GitLabWikiPageNotesFilter(filter);
    }
}
