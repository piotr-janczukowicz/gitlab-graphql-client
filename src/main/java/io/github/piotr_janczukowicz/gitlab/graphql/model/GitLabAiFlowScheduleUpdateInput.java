package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiFlowScheduleUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String description,
        @Nullable String cron,
        @Nullable String cronTimezone,
        @Nullable Boolean active) {
    public GitLabAiFlowScheduleUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("description", description)
                .value("cron", cron)
                .value("cronTimezone", cronTimezone)
                .value("active", active)
                .build();
    }
}
