package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryRepositoryUpdateInput(
        @Nullable String clientMutationId,
        @Experimental @Nullable GitLabArtifactRegistryRemoteSettingsInput settings,
        @Experimental @Nullable List<String> upstreamRepositoryIds,
        @Experimental @Nullable GitLabArtifactRegistryRpmSettingsInput rpmSettings,
        String name,
        @Nullable GitLabArtifactRegistryRepositoryVisibility visibility,
        @Nullable String description) {
    public GitLabArtifactRegistryRepositoryUpdateInput {
        upstreamRepositoryIds = ListUtils.copy(upstreamRepositoryIds);
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("settings", settings, GitLabArtifactRegistryRemoteSettingsInput::toVariable)
                .value("upstreamRepositoryIds", upstreamRepositoryIds)
                .value("rpmSettings", rpmSettings, GitLabArtifactRegistryRpmSettingsInput::toVariable)
                .value("name", name)
                .value("visibility", visibility, GitLabArtifactRegistryRepositoryVisibility::value)
                .value("description", description)
                .build();
    }
}
