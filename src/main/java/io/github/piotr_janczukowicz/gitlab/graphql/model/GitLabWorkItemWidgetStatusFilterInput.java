package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetStatusFilterInput(
        @Nullable String id, @Nullable String name) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("id", id).value("name", name).build();
    }
}
