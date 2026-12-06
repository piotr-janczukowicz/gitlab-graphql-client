package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabTrackingEventInput(
        String action,
        String category,
        @Nullable GitLabJson extra,
        @Nullable String label,
        @Nullable String property,
        @Nullable String value) {
    public GitLabTrackingEventInput {
        requireNonNull(action, "action");
        requireNonNull(category, "category");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("action", action)
                .value("category", category)
                .value("extra", extra)
                .value("label", label)
                .value("property", property)
                .value("value", value)
                .build();
    }
}
