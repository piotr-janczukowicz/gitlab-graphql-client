package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogItemConsumerVariableInput(
        @Nullable Boolean destroy,
        @Nullable String id,
        @Nullable String key,
        @Nullable Boolean masked,
        @Nullable String value) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("destroy", destroy)
                .value("id", id)
                .value("key", key)
                .value("masked", masked)
                .value("value", value)
                .build();
    }
}
