package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVirtualRegistriesSettingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabVirtualRegistriesSettingSelectorImpl implements GitLabVirtualRegistriesSettingSelector {

    private final Cursor cursor;

    GitLabVirtualRegistriesSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }
}
