package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryRepositoryCreateInput(
        @Nullable String clientMutationId,
        @Experimental @Nullable GitLabArtifactCentralRemoteSettingsInput settings,
        @Experimental @Nullable List<String> upstreamRepositoryIds,
        @Experimental @Nullable GitLabArtifactCentralRpmSettingsInput rpmSettings,
        @Experimental @Nullable GitLabArtifactCentralDebianSettingsInput debianSettings,
        String name,
        GitLabArtifactCentralRepositoryFormat format,
        @Nullable GitLabArtifactCentralRepositoryKind kind,
        @Nullable GitLabArtifactCentralRepositoryVisibility visibility,
        @Nullable String description) {
    public GitLabArtifactRegistryRepositoryCreateInput {
        upstreamRepositoryIds = ListUtils.copy(upstreamRepositoryIds);
        requireNonNull(name, "name");
        requireNonNull(format, "format");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("settings", settings, GitLabArtifactCentralRemoteSettingsInput::toVariable)
                .value("upstreamRepositoryIds", upstreamRepositoryIds)
                .value("rpmSettings", rpmSettings, GitLabArtifactCentralRpmSettingsInput::toVariable)
                .value("debianSettings", debianSettings, GitLabArtifactCentralDebianSettingsInput::toVariable)
                .value("name", name)
                .value("format", format, GitLabArtifactCentralRepositoryFormat::value)
                .value("kind", kind, GitLabArtifactCentralRepositoryKind::value)
                .value("visibility", visibility, GitLabArtifactCentralRepositoryVisibility::value)
                .value("description", description)
                .build();
    }
}
