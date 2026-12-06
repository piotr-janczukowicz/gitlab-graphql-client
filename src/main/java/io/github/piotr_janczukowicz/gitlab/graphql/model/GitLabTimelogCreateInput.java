package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabTimelogCreateInput(
        @Nullable String clientMutationId,
        String timeSpent,
        @Nullable Instant spentAt,
        String summary,
        String issuableId) {
    public GitLabTimelogCreateInput {
        requireNonNull(timeSpent, "timeSpent");
        requireNonNull(summary, "summary");
        requireNonNull(issuableId, "issuableId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("timeSpent", timeSpent)
                .value("spentAt", spentAt, Object::toString)
                .value("summary", summary)
                .value("issuableId", issuableId)
                .build();
    }
}
