package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositorySummarySettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralUpstreamRepositorySummarySettingsSelectorImpl
        implements GitLabArtifactCentralUpstreamRepositorySummarySettingsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralUpstreamRepositorySummarySettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabArtifactCentralHealthStatus lastHealthStatus() {
        return cursor.scalar(
                "lastHealthStatus",
                LeafType.ofEnum(GitLabArtifactCentralHealthStatus::of, GitLabArtifactCentralHealthStatus.UNKNOWN));
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
