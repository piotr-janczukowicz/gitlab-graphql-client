package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSastCiConfigurationEntityInput(String field, String defaultValue, String value) {
    public GitLabSastCiConfigurationEntityInput {
        requireNonNull(field, "field");
        requireNonNull(defaultValue, "defaultValue");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("field", field)
                .value("defaultValue", defaultValue)
                .value("value", value)
                .build();
    }
}
