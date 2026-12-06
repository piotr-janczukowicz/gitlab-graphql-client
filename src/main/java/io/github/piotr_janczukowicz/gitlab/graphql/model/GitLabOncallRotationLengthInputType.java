package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallRotationLengthInputType(Integer length, GitLabOncallRotationUnitEnum unit) {
    public GitLabOncallRotationLengthInputType {
        requireNonNull(length, "length");
        requireNonNull(unit, "unit");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("length", length)
                .value("unit", unit, GitLabOncallRotationUnitEnum::value)
                .build();
    }
}
