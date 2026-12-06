package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSubscriptionDeleteInput(@Nullable String clientMutationId, String subscriptionId) {
    public GitLabProjectSubscriptionDeleteInput {
        requireNonNull(subscriptionId, "subscriptionId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("subscriptionId", subscriptionId)
                .build();
    }
}
