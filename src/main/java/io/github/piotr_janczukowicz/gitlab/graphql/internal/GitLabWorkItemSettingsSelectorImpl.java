package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabWorkItemSettingsSelectorImpl implements GitLabWorkItemSettingsSelector {

    private final Cursor cursor;

    GitLabWorkItemSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean customizableTypeVisibility() {
        return cursor.requiredScalar("customizableTypeVisibility", LeafType.BOOLEAN);
    }
}
