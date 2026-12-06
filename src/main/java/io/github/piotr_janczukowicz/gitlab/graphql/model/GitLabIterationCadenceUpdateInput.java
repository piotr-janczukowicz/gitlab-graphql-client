package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIterationCadenceUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String title,
        @Nullable Integer durationInWeeks,
        @Nullable Integer iterationsInAdvance,
        @Nullable Instant startDate,
        @Nullable Boolean automatic,
        @Nullable Boolean active,
        @Nullable Boolean rollOver,
        @Nullable String description) {
    public GitLabIterationCadenceUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("title", title)
                .value("durationInWeeks", durationInWeeks)
                .value("iterationsInAdvance", iterationsInAdvance)
                .value("startDate", startDate, Object::toString)
                .value("automatic", automatic)
                .value("active", active)
                .value("rollOver", rollOver)
                .value("description", description)
                .build();
    }
}
