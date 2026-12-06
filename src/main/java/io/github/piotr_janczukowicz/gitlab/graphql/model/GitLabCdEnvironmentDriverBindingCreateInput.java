package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdEnvironmentDriverBindingCreateInput(
        @Nullable String clientMutationId,
        String environmentId,
        GitLabCdEnvironmentDriverBindingInput environmentDriverBinding) {
    public GitLabCdEnvironmentDriverBindingCreateInput {
        requireNonNull(environmentId, "environmentId");
        requireNonNull(environmentDriverBinding, "environmentDriverBinding");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("environmentId", environmentId)
                .value(
                        "environmentDriverBinding",
                        environmentDriverBinding,
                        GitLabCdEnvironmentDriverBindingInput::toVariable)
                .build();
    }
}
