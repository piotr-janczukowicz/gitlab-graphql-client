package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemBulkMoveInput(
        @Nullable String clientMutationId, List<String> ids, String sourceFullPath, String targetFullPath) {
    public GitLabWorkItemBulkMoveInput {
        ids = ListUtils.copyOf(ids, "ids");
        requireNonNull(sourceFullPath, "sourceFullPath");
        requireNonNull(targetFullPath, "targetFullPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ids", ids)
                .value("sourceFullPath", sourceFullPath)
                .value("targetFullPath", targetFullPath)
                .build();
    }
}
