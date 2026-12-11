package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRemoteSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRemoteSettingsSelectorImpl implements GitLabArtifactCentralRemoteSettingsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRemoteSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer cacheValidityHours() {
        return cursor.scalar("cacheValidityHours", LeafType.INT);
    }

    @Override
    public @Nullable Boolean credentialsCleared() {
        return cursor.scalar("credentialsCleared", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean hasCredentials() {
        return cursor.scalar("hasCredentials", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant lastHealthCheckedAt() {
        return cursor.scalar("lastHealthCheckedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabArtifactCentralHealthStatus lastHealthStatus() {
        return cursor.scalar(
                "lastHealthStatus",
                LeafType.ofEnum(GitLabArtifactCentralHealthStatus::of, GitLabArtifactCentralHealthStatus.UNKNOWN));
    }

    @Override
    public @Nullable Integer metadataCacheValidityHours() {
        return cursor.scalar("metadataCacheValidityHours", LeafType.INT);
    }

    @Override
    public @Nullable Boolean snapshotMetadataAlwaysRevalidate() {
        return cursor.scalar("snapshotMetadataAlwaysRevalidate", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
