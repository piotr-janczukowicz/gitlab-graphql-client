package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetTimeTrackingInput(
        @Nullable String timeEstimate, @Nullable GitLabWorkItemWidgetTimeTrackingTimelogInput timelog) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("timeEstimate", timeEstimate)
                .value("timelog", timelog, GitLabWorkItemWidgetTimeTrackingTimelogInput::toVariable)
                .build();
    }
}
