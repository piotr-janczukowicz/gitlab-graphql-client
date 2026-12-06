package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemsHierarchyReorderInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String adjacentWorkItemId,
        @Nullable String parentId,
        @Nullable GitLabRelativePositionType relativePosition) {
    public GitLabWorkItemsHierarchyReorderInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("adjacentWorkItemId", adjacentWorkItemId)
                .value("parentId", parentId)
                .value("relativePosition", relativePosition, GitLabRelativePositionType::value)
                .build();
    }
}
