package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabEpicTreeNodeFieldsInputType(
        String id,
        @Nullable String adjacentReferenceId,
        @Nullable GitLabMoveType relativePosition,
        @Nullable String newParentId) {
    public GitLabEpicTreeNodeFieldsInputType {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("adjacentReferenceId", adjacentReferenceId)
                .value("relativePosition", relativePosition, GitLabMoveType::value)
                .value("newParentId", newParentId)
                .build();
    }
}
