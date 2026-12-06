package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsHierarchyReorderInputBuilder {

    private String clientMutationId;
    private String id;
    private String adjacentWorkItemId;
    private String parentId;
    private GitLabRelativePositionType relativePosition;

    private GitLabWorkItemsHierarchyReorderInputBuilder() {}

    public static GitLabWorkItemsHierarchyReorderInputBuilder builder() {
        return new GitLabWorkItemsHierarchyReorderInputBuilder();
    }

    public static GitLabWorkItemsHierarchyReorderInputBuilder builder(final GitLabWorkItemsHierarchyReorderInput from) {
        return new GitLabWorkItemsHierarchyReorderInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .adjacentWorkItemId(from.adjacentWorkItemId())
                .parentId(from.parentId())
                .relativePosition(from.relativePosition());
    }

    public GitLabWorkItemsHierarchyReorderInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemsHierarchyReorderInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsHierarchyReorderInputBuilder adjacentWorkItemId(final String adjacentWorkItemId) {
        this.adjacentWorkItemId = adjacentWorkItemId;
        return this;
    }

    public GitLabWorkItemsHierarchyReorderInputBuilder parentId(final String parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabWorkItemsHierarchyReorderInputBuilder relativePosition(final GitLabRelativePositionType relativePosition) {
        this.relativePosition = relativePosition;
        return this;
    }

    public GitLabWorkItemsHierarchyReorderInput build() {
        return new GitLabWorkItemsHierarchyReorderInput(clientMutationId, id, adjacentWorkItemId, parentId, relativePosition);
    }
}
