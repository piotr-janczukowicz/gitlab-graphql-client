package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemHierarchyAddChildrenItemsInput(
        @Nullable String clientMutationId, List<String> childrenIds, String id) {
    public GitLabWorkItemHierarchyAddChildrenItemsInput {
        childrenIds = ListUtils.copyOf(childrenIds, "childrenIds");
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("childrenIds", childrenIds)
                .value("id", id)
                .build();
    }
}
