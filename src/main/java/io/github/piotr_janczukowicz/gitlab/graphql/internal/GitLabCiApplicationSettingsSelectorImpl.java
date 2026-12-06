package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiApplicationSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiApplicationSettingsSelectorImpl implements GitLabCiApplicationSettingsSelector {

    private final Cursor cursor;

    GitLabCiApplicationSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean keepLatestArtifact() {
        return cursor.scalar("keepLatestArtifact", LeafType.BOOLEAN);
    }
}
