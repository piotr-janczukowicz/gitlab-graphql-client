package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetProgressInput(
        Integer currentValue,
        @Nullable Integer startValue,
        @Nullable Integer endValue) {
    public GitLabWorkItemWidgetProgressInput {
        requireNonNull(currentValue, "currentValue");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("currentValue", currentValue)
                .value("startValue", startValue)
                .value("endValue", endValue)
                .build();
    }
}
