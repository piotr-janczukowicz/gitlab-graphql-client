package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabImportSourceUserReassignInput(@Nullable String clientMutationId, String id, String assigneeUserId) {
    public GitLabImportSourceUserReassignInput {
        requireNonNull(id, "id");
        requireNonNull(assigneeUserId, "assigneeUserId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("assigneeUserId", assigneeUserId)
                .build();
    }
}
