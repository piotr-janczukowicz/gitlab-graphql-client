package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabTodoSnoozeManyInput(@Nullable String clientMutationId, List<String> ids, Instant snoozeUntil) {
    public GitLabTodoSnoozeManyInput {
        ids = ListUtils.copyOf(ids, "ids");
        requireNonNull(snoozeUntil, "snoozeUntil");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ids", ids)
                .value("snoozeUntil", snoozeUntil, Object::toString)
                .build();
    }
}
