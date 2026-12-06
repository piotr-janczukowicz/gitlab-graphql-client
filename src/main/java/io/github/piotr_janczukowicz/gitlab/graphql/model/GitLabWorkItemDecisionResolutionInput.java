package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemDecisionResolutionInput(
        String decision,
        @Nullable String rationale,
        @Nullable String resolvedById) {
    public GitLabWorkItemDecisionResolutionInput {
        requireNonNull(decision, "decision");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("decision", decision)
                .value("rationale", rationale)
                .value("resolvedById", resolvedById)
                .build();
    }
}
