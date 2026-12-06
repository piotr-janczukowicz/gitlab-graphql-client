package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDastProfileScheduleInput(
        @Nullable Boolean active,
        @Nullable Instant startsAt,
        @Nullable String timezone,
        @Nullable GitLabDastProfileCadenceInput cadence) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("active", active)
                .value("startsAt", startsAt, Object::toString)
                .value("timezone", timezone)
                .value("cadence", cadence, GitLabDastProfileCadenceInput::toVariable)
                .build();
    }
}
