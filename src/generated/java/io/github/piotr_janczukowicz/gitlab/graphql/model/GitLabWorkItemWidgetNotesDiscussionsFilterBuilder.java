package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetNotesDiscussionsFilterBuilder {

    private GitLabNotesFilterType filter;
    private GitLabWorkItemDiscussionsSort sort;

    private GitLabWorkItemWidgetNotesDiscussionsFilterBuilder() {}

    public static GitLabWorkItemWidgetNotesDiscussionsFilterBuilder builder() {
        return new GitLabWorkItemWidgetNotesDiscussionsFilterBuilder();
    }

    public static GitLabWorkItemWidgetNotesDiscussionsFilterBuilder builder(final GitLabWorkItemWidgetNotesDiscussionsFilter from) {
        return new GitLabWorkItemWidgetNotesDiscussionsFilterBuilder()
                .filter(from.filter())
                .sort(from.sort());
    }

    public GitLabWorkItemWidgetNotesDiscussionsFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabWorkItemWidgetNotesDiscussionsFilterBuilder sort(final GitLabWorkItemDiscussionsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabWorkItemWidgetNotesDiscussionsFilter build() {
        return new GitLabWorkItemWidgetNotesDiscussionsFilter(filter, sort);
    }
}
