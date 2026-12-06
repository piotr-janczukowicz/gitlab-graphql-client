package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetHierarchyUpdateInput(
        @Nullable String adjacentWorkItemId,
        @Nullable List<String> childrenIds,
        @Nullable OptionalNull<String> parentId,
        @Nullable GitLabRelativePositionType relativePosition) {
    public GitLabWorkItemWidgetHierarchyUpdateInput {
        childrenIds = ListUtils.copy(childrenIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("adjacentWorkItemId", adjacentWorkItemId)
                .value("childrenIds", childrenIds)
                .clearable("parentId", parentId)
                .value("relativePosition", relativePosition, GitLabRelativePositionType::value)
                .build();
    }
}
