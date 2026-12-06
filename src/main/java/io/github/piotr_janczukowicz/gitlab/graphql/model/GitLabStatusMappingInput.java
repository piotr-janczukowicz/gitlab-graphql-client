package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabStatusMappingInput(String oldStatusId, String newStatusId) {
    public GitLabStatusMappingInput {
        requireNonNull(oldStatusId, "oldStatusId");
        requireNonNull(newStatusId, "newStatusId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("oldStatusId", oldStatusId)
                .value("newStatusId", newStatusId)
                .build();
    }
}
