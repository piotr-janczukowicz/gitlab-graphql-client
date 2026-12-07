package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiGovernanceSessionNegatedFilterInput(
        @Nullable String flowType,
        @Nullable String projectPath,
        @Nullable String triggeredByUserId,
        @Nullable GitLabAiGovernanceSessionTriggerEventType triggerEventType) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("flowType", flowType)
                .value("projectPath", projectPath)
                .value("triggeredByUserId", triggeredByUserId)
                .value("triggerEventType", triggerEventType, GitLabAiGovernanceSessionTriggerEventType::value)
                .build();
    }
}
