package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateCustomDashboardInput(
        @Nullable String clientMutationId,
        String id,
        @Deprecated(since = "19.6") @Nullable String name,
        @Deprecated(since = "19.6") @Nullable String description,
        @Nullable GitLabJson config) {
    public GitLabUpdateCustomDashboardInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("description", description)
                .value("config", config)
                .build();
    }
}
