package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCdSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiCdSettingsSelectorImpl implements GitLabCiCdSettingsSelector {

    private final Cursor cursor;

    GitLabCiCdSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String pipelineVariablesDefaultRole() {
        return cursor.scalar("pipelineVariablesDefaultRole", LeafType.STRING);
    }
}
