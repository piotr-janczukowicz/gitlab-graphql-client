package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiFlowScheduleCreateInput(
        @Nullable String clientMutationId,
        String flowTriggerId,
        String description,
        String cron,
        String cronTimezone,
        @Nullable Boolean active) {
    public GitLabAiFlowScheduleCreateInput {
        requireNonNull(flowTriggerId, "flowTriggerId");
        requireNonNull(description, "description");
        requireNonNull(cron, "cron");
        requireNonNull(cronTimezone, "cronTimezone");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("flowTriggerId", flowTriggerId)
                .value("description", description)
                .value("cron", cron)
                .value("cronTimezone", cronTimezone)
                .value("active", active)
                .build();
    }
}
