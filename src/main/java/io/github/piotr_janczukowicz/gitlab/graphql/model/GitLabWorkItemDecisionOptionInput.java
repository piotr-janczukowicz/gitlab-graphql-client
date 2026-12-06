package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemDecisionOptionInput(
        String content,
        @Nullable String description,
        @Nullable Boolean recommended) {
    public GitLabWorkItemDecisionOptionInput {
        requireNonNull(content, "content");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("content", content)
                .value("description", description)
                .value("recommended", recommended)
                .build();
    }
}
