package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUserCustomAttributeSetInput(
        @Nullable String clientMutationId, String userId, String key, String value) {
    public GitLabUserCustomAttributeSetInput {
        requireNonNull(userId, "userId");
        requireNonNull(key, "key");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("userId", userId)
                .value("key", key)
                .value("value", value)
                .build();
    }
}
