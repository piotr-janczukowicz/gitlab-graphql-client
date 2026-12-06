package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdEnvironmentCreateInput(
        @Nullable String clientMutationId,
        String organizationId,
        String name,
        @Nullable String description,
        GitLabCdEnvironmentTier tier,
        GitLabCdEnvironmentDriverBindingInput environmentDriverBinding) {
    public GitLabCdEnvironmentCreateInput {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(name, "name");
        requireNonNull(tier, "tier");
        requireNonNull(environmentDriverBinding, "environmentDriverBinding");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("name", name)
                .value("description", description)
                .value("tier", tier, GitLabCdEnvironmentTier::value)
                .value(
                        "environmentDriverBinding",
                        environmentDriverBinding,
                        GitLabCdEnvironmentDriverBindingInput::toVariable)
                .build();
    }
}
