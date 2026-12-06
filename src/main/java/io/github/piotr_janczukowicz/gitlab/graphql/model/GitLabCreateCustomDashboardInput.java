package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateCustomDashboardInput(
        @Nullable String clientMutationId,
        @Nullable String organizationId,
        @Deprecated(since = "19.6") @Nullable String name,
        @Deprecated(since = "19.6") @Nullable String description,
        GitLabJson config,
        @Nullable String namespaceId) {
    public GitLabCreateCustomDashboardInput {
        requireNonNull(config, "config");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("name", name)
                .value("description", description)
                .value("config", config)
                .value("namespaceId", namespaceId)
                .build();
    }
}
