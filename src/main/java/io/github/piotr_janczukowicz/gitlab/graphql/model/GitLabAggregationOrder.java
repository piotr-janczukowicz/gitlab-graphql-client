package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAggregationOrder(
        GitLabSortDirectionEnum direction,
        String identifier,
        @Nullable GitLabJson parameters) {
    public GitLabAggregationOrder {
        requireNonNull(direction, "direction");
        requireNonNull(identifier, "identifier");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("direction", direction, GitLabSortDirectionEnum::value)
                .value("identifier", identifier)
                .value("parameters", parameters)
                .build();
    }
}
