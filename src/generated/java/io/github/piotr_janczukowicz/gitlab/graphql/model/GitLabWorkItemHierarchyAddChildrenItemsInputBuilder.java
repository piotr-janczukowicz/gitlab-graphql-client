package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemHierarchyAddChildrenItemsInputBuilder {

    private String clientMutationId;
    private List<String> childrenIds;
    private String id;

    private GitLabWorkItemHierarchyAddChildrenItemsInputBuilder() {}

    public static GitLabWorkItemHierarchyAddChildrenItemsInputBuilder builder() {
        return new GitLabWorkItemHierarchyAddChildrenItemsInputBuilder();
    }

    public static GitLabWorkItemHierarchyAddChildrenItemsInputBuilder builder(final GitLabWorkItemHierarchyAddChildrenItemsInput from) {
        return new GitLabWorkItemHierarchyAddChildrenItemsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .childrenIds(from.childrenIds())
                .id(from.id());
    }

    public GitLabWorkItemHierarchyAddChildrenItemsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemHierarchyAddChildrenItemsInputBuilder childrenIds(final List<String> childrenIds) {
        this.childrenIds = childrenIds;
        return this;
    }

    public GitLabWorkItemHierarchyAddChildrenItemsInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemHierarchyAddChildrenItemsInput build() {
        return new GitLabWorkItemHierarchyAddChildrenItemsInput(clientMutationId, childrenIds, id);
    }
}
