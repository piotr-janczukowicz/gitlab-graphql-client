package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetHierarchyChildrenFilterBuilder {

    private GitLabWorkItemState state;

    private GitLabWorkItemWidgetHierarchyChildrenFilterBuilder() {}

    public static GitLabWorkItemWidgetHierarchyChildrenFilterBuilder builder() {
        return new GitLabWorkItemWidgetHierarchyChildrenFilterBuilder();
    }

    public static GitLabWorkItemWidgetHierarchyChildrenFilterBuilder builder(final GitLabWorkItemWidgetHierarchyChildrenFilter from) {
        return new GitLabWorkItemWidgetHierarchyChildrenFilterBuilder()
                .state(from.state());
    }

    public GitLabWorkItemWidgetHierarchyChildrenFilterBuilder state(final GitLabWorkItemState state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemWidgetHierarchyChildrenFilter build() {
        return new GitLabWorkItemWidgetHierarchyChildrenFilter(state);
    }
}
