package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSubscriptionActivateInput(@Nullable String clientMutationId, String activationCode) {
    public GitLabSubscriptionActivateInput {
        requireNonNull(activationCode, "activationCode");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("activationCode", activationCode)
                .build();
    }
}
