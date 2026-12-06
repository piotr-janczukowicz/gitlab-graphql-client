package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoContextExclusionSettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabDuoContextExclusionSettingsSelectorImpl implements GitLabDuoContextExclusionSettingsSelector {

    private final Cursor cursor;

    GitLabDuoContextExclusionSettingsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> exclusionRules() {
        return cursor.scalarList("exclusionRules", LeafType.STRING);
    }
}
