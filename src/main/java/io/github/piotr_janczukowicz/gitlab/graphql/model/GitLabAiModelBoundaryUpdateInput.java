package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiModelBoundaryUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String fullPath,
        @Nullable Boolean instance,
        @Nullable List<String> excludedDeveloperCountries,
        @Nullable List<String> blockedFamilies,
        @Nullable List<String> blockedProviders,
        @Nullable List<GitLabAiModelBoundaryBlockedModelInput> blockedModels) {
    public GitLabAiModelBoundaryUpdateInput {
        excludedDeveloperCountries = ListUtils.copy(excludedDeveloperCountries);
        blockedFamilies = ListUtils.copy(blockedFamilies);
        blockedProviders = ListUtils.copy(blockedProviders);
        blockedModels = ListUtils.copy(blockedModels);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("instance", instance)
                .value("excludedDeveloperCountries", excludedDeveloperCountries)
                .value("blockedFamilies", blockedFamilies)
                .value("blockedProviders", blockedProviders)
                .values("blockedModels", blockedModels, GitLabAiModelBoundaryBlockedModelInput::toVariable)
                .build();
    }
}
