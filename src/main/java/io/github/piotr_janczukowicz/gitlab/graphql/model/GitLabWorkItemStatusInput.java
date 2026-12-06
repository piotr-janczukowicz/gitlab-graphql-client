package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemStatusInput(
        @Nullable String id,
        @Nullable String name,
        @Nullable String color,
        @Nullable String description,
        @Nullable GitLabWorkItemStatusCategoryEnum category) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("name", name)
                .value("color", color)
                .value("description", description)
                .value("category", category, GitLabWorkItemStatusCategoryEnum::value)
                .build();
    }
}
