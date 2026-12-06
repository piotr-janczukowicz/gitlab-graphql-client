package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabEpicSetSubscriptionInput(
        @Nullable String clientMutationId, String iid, String groupPath, Boolean subscribedState) {
    public GitLabEpicSetSubscriptionInput {
        requireNonNull(iid, "iid");
        requireNonNull(groupPath, "groupPath");
        requireNonNull(subscribedState, "subscribedState");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("iid", iid)
                .value("groupPath", groupPath)
                .value("subscribedState", subscribedState)
                .build();
    }
}
