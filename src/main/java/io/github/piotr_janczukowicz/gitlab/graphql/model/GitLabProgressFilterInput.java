package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProgressFilterInput(
        @Nullable Integer greaterThanOrEqualTo, @Nullable Integer lessThanOrEqualTo) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("greaterThanOrEqualTo", greaterThanOrEqualTo)
                .value("lessThanOrEqualTo", lessThanOrEqualTo)
                .build();
    }
}
