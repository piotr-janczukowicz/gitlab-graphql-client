package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateDependencyProxyImageTtlGroupPolicyInput(
        @Nullable String clientMutationId,
        String groupPath,
        @Nullable Boolean enabled,
        @Nullable Integer ttl) {
    public GitLabUpdateDependencyProxyImageTtlGroupPolicyInput {
        requireNonNull(groupPath, "groupPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("groupPath", groupPath)
                .value("enabled", enabled)
                .value("ttl", ttl)
                .build();
    }
}
