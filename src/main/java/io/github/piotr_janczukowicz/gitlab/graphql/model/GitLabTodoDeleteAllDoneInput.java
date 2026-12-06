package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabTodoDeleteAllDoneInput(
        @Nullable String clientMutationId, @Nullable Instant updatedBefore) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("updatedBefore", updatedBefore, Object::toString)
                .build();
    }
}
