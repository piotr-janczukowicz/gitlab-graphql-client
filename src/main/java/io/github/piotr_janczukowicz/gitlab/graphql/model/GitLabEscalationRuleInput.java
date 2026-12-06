package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabEscalationRuleInput(
        @Nullable String oncallScheduleIid,
        @Nullable String username,
        Integer elapsedTimeSeconds,
        GitLabEscalationRuleStatus status) {
    public GitLabEscalationRuleInput {
        requireNonNull(elapsedTimeSeconds, "elapsedTimeSeconds");
        requireNonNull(status, "status");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("oncallScheduleIid", oncallScheduleIid)
                .value("username", username)
                .value("elapsedTimeSeconds", elapsedTimeSeconds)
                .value("status", status, GitLabEscalationRuleStatus::value)
                .build();
    }
}
