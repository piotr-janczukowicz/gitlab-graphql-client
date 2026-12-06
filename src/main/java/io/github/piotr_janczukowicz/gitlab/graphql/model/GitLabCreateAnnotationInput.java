package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabCreateAnnotationInput(
        @Nullable String clientMutationId,
        @Nullable String environmentId,
        @Nullable String clusterId,
        Instant startingAt,
        @Nullable Instant endingAt,
        String dashboardPath,
        String description) {
    public GitLabCreateAnnotationInput {
        requireNonNull(startingAt, "startingAt");
        requireNonNull(dashboardPath, "dashboardPath");
        requireNonNull(description, "description");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("environmentId", environmentId)
                .value("clusterId", clusterId)
                .value("startingAt", startingAt, Object::toString)
                .value("endingAt", endingAt, Object::toString)
                .value("dashboardPath", dashboardPath)
                .value("description", description)
                .build();
    }
}
