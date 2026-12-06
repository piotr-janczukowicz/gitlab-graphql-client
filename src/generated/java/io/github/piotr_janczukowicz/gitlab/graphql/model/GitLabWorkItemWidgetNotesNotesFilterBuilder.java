package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetNotesNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabWorkItemWidgetNotesNotesFilterBuilder() {}

    public static GitLabWorkItemWidgetNotesNotesFilterBuilder builder() {
        return new GitLabWorkItemWidgetNotesNotesFilterBuilder();
    }

    public static GitLabWorkItemWidgetNotesNotesFilterBuilder builder(final GitLabWorkItemWidgetNotesNotesFilter from) {
        return new GitLabWorkItemWidgetNotesNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabWorkItemWidgetNotesNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabWorkItemWidgetNotesNotesFilter build() {
        return new GitLabWorkItemWidgetNotesNotesFilter(filter);
    }
}
