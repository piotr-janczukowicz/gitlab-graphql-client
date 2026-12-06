package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabInstanceSecretsManagerUnenrollInput(
        @Nullable String clientMutationId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("clientMutationId", clientMutationId).build();
    }
}
