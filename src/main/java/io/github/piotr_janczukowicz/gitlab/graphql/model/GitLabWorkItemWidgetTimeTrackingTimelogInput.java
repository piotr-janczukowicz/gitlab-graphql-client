package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetTimeTrackingTimelogInput(
        String timeSpent,
        @Nullable Instant spentAt,
        @Nullable String summary) {
    public GitLabWorkItemWidgetTimeTrackingTimelogInput {
        requireNonNull(timeSpent, "timeSpent");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("timeSpent", timeSpent)
                .value("spentAt", spentAt, Object::toString)
                .value("summary", summary)
                .build();
    }
}
