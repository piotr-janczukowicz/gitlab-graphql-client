package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiModelBoundaryBlockedModelInput(String baseModel, GitLabAiModelBoundaryBlockReason reason) {
    public GitLabAiModelBoundaryBlockedModelInput {
        requireNonNull(baseModel, "baseModel");
        requireNonNull(reason, "reason");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("baseModel", baseModel)
                .value("reason", reason, GitLabAiModelBoundaryBlockReason::value)
                .build();
    }
}
