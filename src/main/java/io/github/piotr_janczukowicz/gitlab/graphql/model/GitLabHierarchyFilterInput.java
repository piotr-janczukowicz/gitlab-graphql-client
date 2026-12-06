package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabHierarchyFilterInput(
        @Nullable List<String> parentIds,
        @Nullable Boolean includeDescendantWorkItems,
        @Experimental @Nullable GitLabWorkItemParentWildcardId parentWildcardId) {
    public GitLabHierarchyFilterInput {
        parentIds = ListUtils.copy(parentIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("parentIds", parentIds)
                .value("includeDescendantWorkItems", includeDescendantWorkItems)
                .value("parentWildcardId", parentWildcardId, GitLabWorkItemParentWildcardId::value)
                .build();
    }
}
