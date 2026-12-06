package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemSavedViewReorderInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String moveBeforeId,
        @Nullable String moveAfterId) {
    public GitLabWorkItemSavedViewReorderInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("moveBeforeId", moveBeforeId)
                .value("moveAfterId", moveAfterId)
                .build();
    }
}
