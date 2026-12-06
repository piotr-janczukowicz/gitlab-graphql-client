package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetHierarchyUpdateInputBuilder {

    private String adjacentWorkItemId;
    private List<String> childrenIds;
    private OptionalNull<String> parentId;
    private GitLabRelativePositionType relativePosition;

    private GitLabWorkItemWidgetHierarchyUpdateInputBuilder() {}

    public static GitLabWorkItemWidgetHierarchyUpdateInputBuilder builder() {
        return new GitLabWorkItemWidgetHierarchyUpdateInputBuilder();
    }

    public static GitLabWorkItemWidgetHierarchyUpdateInputBuilder builder(final GitLabWorkItemWidgetHierarchyUpdateInput from) {
        return new GitLabWorkItemWidgetHierarchyUpdateInputBuilder()
                .adjacentWorkItemId(from.adjacentWorkItemId())
                .childrenIds(from.childrenIds())
                .parentId(from.parentId())
                .relativePosition(from.relativePosition());
    }

    public GitLabWorkItemWidgetHierarchyUpdateInputBuilder adjacentWorkItemId(final String adjacentWorkItemId) {
        this.adjacentWorkItemId = adjacentWorkItemId;
        return this;
    }

    public GitLabWorkItemWidgetHierarchyUpdateInputBuilder childrenIds(final List<String> childrenIds) {
        this.childrenIds = childrenIds;
        return this;
    }

    public GitLabWorkItemWidgetHierarchyUpdateInputBuilder parentId(final OptionalNull<String> parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabWorkItemWidgetHierarchyUpdateInputBuilder relativePosition(final GitLabRelativePositionType relativePosition) {
        this.relativePosition = relativePosition;
        return this;
    }

    public GitLabWorkItemWidgetHierarchyUpdateInput build() {
        return new GitLabWorkItemWidgetHierarchyUpdateInput(adjacentWorkItemId, childrenIds, parentId, relativePosition);
    }
}
