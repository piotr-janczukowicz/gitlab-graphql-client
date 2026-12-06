package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetColorInput(String color) {
    public GitLabWorkItemWidgetColorInput {
        requireNonNull(color, "color");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("color", color).build();
    }
}
