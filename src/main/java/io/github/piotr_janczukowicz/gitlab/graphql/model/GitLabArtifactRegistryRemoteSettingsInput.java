package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryRemoteSettingsInput(
        @Experimental @Nullable String url,
        @Experimental @Nullable Integer cacheValidityHours,
        @Experimental @Nullable Integer metadataCacheValidityHours,
        @Experimental @Nullable Boolean snapshotMetadataAlwaysRevalidate,
        @Experimental @Nullable OptionalNull<GitLabArtifactRegistryRemoteCredentialsInput> credentials) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("url", url)
                .value("cacheValidityHours", cacheValidityHours)
                .value("metadataCacheValidityHours", metadataCacheValidityHours)
                .value("snapshotMetadataAlwaysRevalidate", snapshotMetadataAlwaysRevalidate)
                .clearable("credentials", credentials, GitLabArtifactRegistryRemoteCredentialsInput::toVariable)
                .build();
    }
}
