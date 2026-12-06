package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabHierarchyFilterInputBuilder {

    private List<String> parentIds;
    private Boolean includeDescendantWorkItems;
    private GitLabWorkItemParentWildcardId parentWildcardId;

    private GitLabHierarchyFilterInputBuilder() {}

    public static GitLabHierarchyFilterInputBuilder builder() {
        return new GitLabHierarchyFilterInputBuilder();
    }

    public static GitLabHierarchyFilterInputBuilder builder(final GitLabHierarchyFilterInput from) {
        return new GitLabHierarchyFilterInputBuilder()
                .parentIds(from.parentIds())
                .includeDescendantWorkItems(from.includeDescendantWorkItems())
                .parentWildcardId(from.parentWildcardId());
    }

    public GitLabHierarchyFilterInputBuilder parentIds(final List<String> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabHierarchyFilterInputBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabHierarchyFilterInputBuilder parentWildcardId(final GitLabWorkItemParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabHierarchyFilterInput build() {
        return new GitLabHierarchyFilterInput(parentIds, includeDescendantWorkItems, parentWildcardId);
    }
}
