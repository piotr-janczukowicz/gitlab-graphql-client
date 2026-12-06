package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDiscussionToggleResolveInput(@Nullable String clientMutationId, String id, Boolean resolve) {
    public GitLabDiscussionToggleResolveInput {
        requireNonNull(id, "id");
        requireNonNull(resolve, "resolve");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("resolve", resolve)
                .build();
    }
}
