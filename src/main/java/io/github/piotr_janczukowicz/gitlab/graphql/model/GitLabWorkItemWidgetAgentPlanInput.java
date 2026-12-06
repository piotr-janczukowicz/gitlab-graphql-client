package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetAgentPlanInput(
        @Nullable String content,
        @Experimental @Nullable Integer readinessScore,
        @Experimental @Nullable String readinessScoreFeedback) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("content", content)
                .value("readinessScore", readinessScore)
                .value("readinessScoreFeedback", readinessScoreFeedback)
                .build();
    }
}
