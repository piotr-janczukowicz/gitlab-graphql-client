package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallRotationActivePeriodInputType(String startTime, String endTime) {
    public GitLabOncallRotationActivePeriodInputType {
        requireNonNull(startTime, "startTime");
        requireNonNull(endTime, "endTime");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("startTime", startTime)
                .value("endTime", endTime)
                .build();
    }
}
