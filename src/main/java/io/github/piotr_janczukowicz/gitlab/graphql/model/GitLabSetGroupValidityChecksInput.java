package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSetGroupValidityChecksInput(
        @Nullable String clientMutationId,
        Boolean validityChecksEnabled,
        String namespacePath,
        @Nullable List<Integer> projectsToExclude) {
    public GitLabSetGroupValidityChecksInput {
        requireNonNull(validityChecksEnabled, "validityChecksEnabled");
        requireNonNull(namespacePath, "namespacePath");
        projectsToExclude = ListUtils.copy(projectsToExclude);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("validityChecksEnabled", validityChecksEnabled)
                .value("namespacePath", namespacePath)
                .value("projectsToExclude", projectsToExclude)
                .build();
    }
}
