package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitParentNamesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabCommitParentNamesSelectorImpl implements GitLabCommitParentNamesSelector {

    private final Cursor cursor;

    GitLabCommitParentNamesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> names() {
        return cursor.scalarList("names", LeafType.STRING);
    }
}
