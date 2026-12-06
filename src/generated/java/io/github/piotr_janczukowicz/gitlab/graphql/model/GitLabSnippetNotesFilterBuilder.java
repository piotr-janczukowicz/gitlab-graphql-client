package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSnippetNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabSnippetNotesFilterBuilder() {}

    public static GitLabSnippetNotesFilterBuilder builder() {
        return new GitLabSnippetNotesFilterBuilder();
    }

    public static GitLabSnippetNotesFilterBuilder builder(final GitLabSnippetNotesFilter from) {
        return new GitLabSnippetNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabSnippetNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabSnippetNotesFilter build() {
        return new GitLabSnippetNotesFilter(filter);
    }
}
