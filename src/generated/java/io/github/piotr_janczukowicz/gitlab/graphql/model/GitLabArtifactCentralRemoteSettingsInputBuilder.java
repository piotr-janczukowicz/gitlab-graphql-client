package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabArtifactCentralRemoteSettingsInputBuilder {

    private String url;
    private Integer cacheValidityHours;
    private Integer metadataCacheValidityHours;
    private Boolean snapshotMetadataAlwaysRevalidate;
    private OptionalNull<GitLabArtifactCentralRemoteCredentialsInput> credentials;

    private GitLabArtifactCentralRemoteSettingsInputBuilder() {}

    public static GitLabArtifactCentralRemoteSettingsInputBuilder builder() {
        return new GitLabArtifactCentralRemoteSettingsInputBuilder();
    }

    public static GitLabArtifactCentralRemoteSettingsInputBuilder builder(final GitLabArtifactCentralRemoteSettingsInput from) {
        return new GitLabArtifactCentralRemoteSettingsInputBuilder()
                .url(from.url())
                .cacheValidityHours(from.cacheValidityHours())
                .metadataCacheValidityHours(from.metadataCacheValidityHours())
                .snapshotMetadataAlwaysRevalidate(from.snapshotMetadataAlwaysRevalidate())
                .credentials(from.credentials());
    }

    public GitLabArtifactCentralRemoteSettingsInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabArtifactCentralRemoteSettingsInputBuilder cacheValidityHours(final Integer cacheValidityHours) {
        this.cacheValidityHours = cacheValidityHours;
        return this;
    }

    public GitLabArtifactCentralRemoteSettingsInputBuilder metadataCacheValidityHours(final Integer metadataCacheValidityHours) {
        this.metadataCacheValidityHours = metadataCacheValidityHours;
        return this;
    }

    public GitLabArtifactCentralRemoteSettingsInputBuilder snapshotMetadataAlwaysRevalidate(final Boolean snapshotMetadataAlwaysRevalidate) {
        this.snapshotMetadataAlwaysRevalidate = snapshotMetadataAlwaysRevalidate;
        return this;
    }

    public GitLabArtifactCentralRemoteSettingsInputBuilder credentials(final OptionalNull<GitLabArtifactCentralRemoteCredentialsInput> credentials) {
        this.credentials = credentials;
        return this;
    }

    public GitLabArtifactCentralRemoteSettingsInput build() {
        return new GitLabArtifactCentralRemoteSettingsInput(url, cacheValidityHours, metadataCacheValidityHours, snapshotMetadataAlwaysRevalidate, credentials);
    }
}
