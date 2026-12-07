package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSpendProfileCreateInput(
        @Nullable String clientMutationId,
        @Nullable String namespacePath,
        @Nullable String organizationId,
        String name,
        @Nullable Double sharedCap,
        Boolean sharedCapEnabled,
        @Nullable Boolean isDefault) {
    public GitLabSpendProfileCreateInput {
        requireNonNull(name, "name");
        requireNonNull(sharedCapEnabled, "sharedCapEnabled");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("organizationId", organizationId)
                .value("name", name)
                .value("sharedCap", sharedCap)
                .value("sharedCapEnabled", sharedCapEnabled)
                .value("isDefault", isDefault)
                .build();
    }
}
