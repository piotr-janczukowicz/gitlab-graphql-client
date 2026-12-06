package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityUpdateTrackedContextQuotaInput(
        @Nullable String clientMutationId, String organizationId, Integer quota) {
    public GitLabSecurityUpdateTrackedContextQuotaInput {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(quota, "quota");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("quota", quota)
                .build();
    }
}
