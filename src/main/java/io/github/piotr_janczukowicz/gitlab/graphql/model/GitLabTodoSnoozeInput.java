package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabTodoSnoozeInput(@Nullable String clientMutationId, String id, Instant snoozeUntil) {
    public GitLabTodoSnoozeInput {
        requireNonNull(id, "id");
        requireNonNull(snoozeUntil, "snoozeUntil");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("snoozeUntil", snoozeUntil, Object::toString)
                .build();
    }
}
