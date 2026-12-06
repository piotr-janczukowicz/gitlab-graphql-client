package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateValueStreamStageInput(
        @Nullable String name,
        @Nullable Boolean custom,
        @Nullable GitLabValueStreamStageEvent endEventIdentifier,
        @Nullable String endEventLabelId,
        @Nullable Boolean hidden,
        @Nullable GitLabValueStreamStageEvent startEventIdentifier,
        @Nullable String startEventLabelId,
        @Nullable String id) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("custom", custom)
                .value("endEventIdentifier", endEventIdentifier, GitLabValueStreamStageEvent::value)
                .value("endEventLabelId", endEventLabelId)
                .value("hidden", hidden)
                .value("startEventIdentifier", startEventIdentifier, GitLabValueStreamStageEvent::value)
                .value("startEventLabelId", startEventLabelId)
                .value("id", id)
                .build();
    }
}
