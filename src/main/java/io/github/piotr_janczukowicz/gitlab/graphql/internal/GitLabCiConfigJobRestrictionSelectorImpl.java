package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobRestrictionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabCiConfigJobRestrictionSelectorImpl implements GitLabCiConfigJobRestrictionSelector {

    private final Cursor cursor;

    GitLabCiConfigJobRestrictionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> refs() {
        return cursor.scalarList("refs", LeafType.STRING);
    }
}
