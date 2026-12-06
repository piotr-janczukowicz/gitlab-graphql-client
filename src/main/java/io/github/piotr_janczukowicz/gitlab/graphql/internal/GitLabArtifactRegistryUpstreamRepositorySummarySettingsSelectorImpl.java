package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImpl
        implements GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabArtifactRegistryHealthStatus lastHealthStatus() {
        return cursor.scalar(
                "lastHealthStatus",
                LeafType.ofEnum(GitLabArtifactRegistryHealthStatus::of, GitLabArtifactRegistryHealthStatus.UNKNOWN));
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
