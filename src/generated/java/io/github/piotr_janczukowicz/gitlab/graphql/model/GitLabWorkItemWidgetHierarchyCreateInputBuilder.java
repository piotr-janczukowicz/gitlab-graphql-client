package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetHierarchyCreateInputBuilder {

    private String parentId;

    private GitLabWorkItemWidgetHierarchyCreateInputBuilder() {}

    public static GitLabWorkItemWidgetHierarchyCreateInputBuilder builder() {
        return new GitLabWorkItemWidgetHierarchyCreateInputBuilder();
    }

    public static GitLabWorkItemWidgetHierarchyCreateInputBuilder builder(final GitLabWorkItemWidgetHierarchyCreateInput from) {
        return new GitLabWorkItemWidgetHierarchyCreateInputBuilder()
                .parentId(from.parentId());
    }

    public GitLabWorkItemWidgetHierarchyCreateInputBuilder parentId(final String parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabWorkItemWidgetHierarchyCreateInput build() {
        return new GitLabWorkItemWidgetHierarchyCreateInput(parentId);
    }
}
