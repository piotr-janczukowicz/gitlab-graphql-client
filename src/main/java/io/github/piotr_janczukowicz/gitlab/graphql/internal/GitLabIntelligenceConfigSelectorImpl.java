package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntelligenceConfigSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabIntelligenceConfigSelectorImpl implements GitLabIntelligenceConfigSelector {

    private final Cursor cursor;

    GitLabIntelligenceConfigSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean dataSourceClickhouse() {
        return cursor.requiredScalar("dataSourceClickhouse", LeafType.BOOLEAN);
    }
}
