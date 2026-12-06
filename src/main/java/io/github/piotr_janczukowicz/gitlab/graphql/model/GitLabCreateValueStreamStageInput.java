package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateValueStreamStageInput(
        String name,
        @Nullable Boolean custom,
        @Nullable GitLabValueStreamStageEvent endEventIdentifier,
        @Nullable String endEventLabelId,
        @Nullable Boolean hidden,
        @Nullable GitLabValueStreamStageEvent startEventIdentifier,
        @Nullable String startEventLabelId) {
    public GitLabCreateValueStreamStageInput {
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("name", name)
                .value("custom", custom)
                .value("endEventIdentifier", endEventIdentifier, GitLabValueStreamStageEvent::value)
                .value("endEventLabelId", endEventLabelId)
                .value("hidden", hidden)
                .value("startEventIdentifier", startEventIdentifier, GitLabValueStreamStageEvent::value)
                .value("startEventLabelId", startEventLabelId)
                .build();
    }
}
