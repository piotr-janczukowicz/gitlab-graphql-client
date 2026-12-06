package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGeoRegistriesBulkUpdateInput(
        @Nullable String clientMutationId,
        GitLabGeoRegistryClass registryClass,
        GitLabGeoRegistriesBulkAction action,
        @Nullable List<String> ids,
        @Nullable GitLabReplicationStateEnum replicationState,
        @Nullable GitLabVerificationStateEnum verificationState) {
    public GitLabGeoRegistriesBulkUpdateInput {
        requireNonNull(registryClass, "registryClass");
        requireNonNull(action, "action");
        ids = ListUtils.copy(ids);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("registryClass", registryClass, GitLabGeoRegistryClass::value)
                .value("action", action, GitLabGeoRegistriesBulkAction::value)
                .value("ids", ids)
                .value("replicationState", replicationState, GitLabReplicationStateEnum::value)
                .value("verificationState", verificationState, GitLabVerificationStateEnum::value)
                .build();
    }
}
