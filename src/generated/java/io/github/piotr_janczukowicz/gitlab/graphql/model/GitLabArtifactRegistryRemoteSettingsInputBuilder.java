package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabArtifactRegistryRemoteSettingsInputBuilder {

    private String url;
    private Integer cacheValidityHours;
    private Integer metadataCacheValidityHours;
    private Boolean snapshotMetadataAlwaysRevalidate;
    private OptionalNull<GitLabArtifactRegistryRemoteCredentialsInput> credentials;

    private GitLabArtifactRegistryRemoteSettingsInputBuilder() {}

    public static GitLabArtifactRegistryRemoteSettingsInputBuilder builder() {
        return new GitLabArtifactRegistryRemoteSettingsInputBuilder();
    }

    public static GitLabArtifactRegistryRemoteSettingsInputBuilder builder(final GitLabArtifactRegistryRemoteSettingsInput from) {
        return new GitLabArtifactRegistryRemoteSettingsInputBuilder()
                .url(from.url())
                .cacheValidityHours(from.cacheValidityHours())
                .metadataCacheValidityHours(from.metadataCacheValidityHours())
                .snapshotMetadataAlwaysRevalidate(from.snapshotMetadataAlwaysRevalidate())
                .credentials(from.credentials());
    }

    public GitLabArtifactRegistryRemoteSettingsInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabArtifactRegistryRemoteSettingsInputBuilder cacheValidityHours(final Integer cacheValidityHours) {
        this.cacheValidityHours = cacheValidityHours;
        return this;
    }

    public GitLabArtifactRegistryRemoteSettingsInputBuilder metadataCacheValidityHours(final Integer metadataCacheValidityHours) {
        this.metadataCacheValidityHours = metadataCacheValidityHours;
        return this;
    }

    public GitLabArtifactRegistryRemoteSettingsInputBuilder snapshotMetadataAlwaysRevalidate(final Boolean snapshotMetadataAlwaysRevalidate) {
        this.snapshotMetadataAlwaysRevalidate = snapshotMetadataAlwaysRevalidate;
        return this;
    }

    public GitLabArtifactRegistryRemoteSettingsInputBuilder credentials(final OptionalNull<GitLabArtifactRegistryRemoteCredentialsInput> credentials) {
        this.credentials = credentials;
        return this;
    }

    public GitLabArtifactRegistryRemoteSettingsInput build() {
        return new GitLabArtifactRegistryRemoteSettingsInput(url, cacheValidityHours, metadataCacheValidityHours, snapshotMetadataAlwaysRevalidate, credentials);
    }
}
