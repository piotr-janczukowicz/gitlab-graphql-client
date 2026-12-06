package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabEpicTreeReorderInput(
        @Nullable String clientMutationId, String baseEpicId, GitLabEpicTreeNodeFieldsInputType moved) {
    public GitLabEpicTreeReorderInput {
        requireNonNull(baseEpicId, "baseEpicId");
        requireNonNull(moved, "moved");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("baseEpicId", baseEpicId)
                .value("moved", moved, GitLabEpicTreeNodeFieldsInputType::toVariable)
                .build();
    }
}
