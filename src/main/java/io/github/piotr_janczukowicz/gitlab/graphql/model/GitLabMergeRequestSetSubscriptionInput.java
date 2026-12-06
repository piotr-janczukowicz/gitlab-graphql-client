package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestSetSubscriptionInput(
        @Nullable String clientMutationId, Boolean subscribedState, String projectPath, String iid) {
    public GitLabMergeRequestSetSubscriptionInput {
        requireNonNull(subscribedState, "subscribedState");
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("subscribedState", subscribedState)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .build();
    }
}
