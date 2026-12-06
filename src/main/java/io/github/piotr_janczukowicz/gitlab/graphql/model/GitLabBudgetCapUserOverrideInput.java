package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabBudgetCapUserOverrideInput(
        @Nullable String userId,
        @Experimental @Nullable String username,
        @Nullable Double cap,
        @Nullable Boolean enabled,
        @Experimental @Nullable Double dailyCap,
        @Experimental @Nullable Boolean dailyEnabled) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("userId", userId)
                .value("username", username)
                .value("cap", cap)
                .value("enabled", enabled)
                .value("dailyCap", dailyCap)
                .value("dailyEnabled", dailyEnabled)
                .build();
    }
}
