package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemDecisionOptionUpdateInput(
        String id,
        @Nullable String content,
        @Nullable String description,
        @Nullable Boolean selected) {
    public GitLabWorkItemDecisionOptionUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("content", content)
                .value("description", description)
                .value("selected", selected)
                .build();
    }
}
