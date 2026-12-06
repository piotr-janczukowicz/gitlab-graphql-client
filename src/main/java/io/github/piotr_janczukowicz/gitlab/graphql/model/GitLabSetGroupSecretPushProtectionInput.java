package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSetGroupSecretPushProtectionInput(
        @Nullable String clientMutationId,
        Boolean secretPushProtectionEnabled,
        String namespacePath,
        @Nullable List<Integer> projectsToExclude) {
    public GitLabSetGroupSecretPushProtectionInput {
        requireNonNull(secretPushProtectionEnabled, "secretPushProtectionEnabled");
        requireNonNull(namespacePath, "namespacePath");
        projectsToExclude = ListUtils.copy(projectsToExclude);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("secretPushProtectionEnabled", secretPushProtectionEnabled)
                .value("namespacePath", namespacePath)
                .value("projectsToExclude", projectsToExclude)
                .build();
    }
}
