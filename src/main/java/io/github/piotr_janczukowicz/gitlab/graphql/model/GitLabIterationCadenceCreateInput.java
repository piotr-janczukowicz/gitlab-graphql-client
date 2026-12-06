package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIterationCadenceCreateInput(
        @Nullable String clientMutationId,
        String groupPath,
        @Nullable String title,
        @Nullable Integer durationInWeeks,
        @Nullable Integer iterationsInAdvance,
        @Nullable Instant startDate,
        Boolean automatic,
        Boolean active,
        @Nullable Boolean rollOver,
        @Nullable String description) {
    public GitLabIterationCadenceCreateInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(automatic, "automatic");
        requireNonNull(active, "active");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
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
