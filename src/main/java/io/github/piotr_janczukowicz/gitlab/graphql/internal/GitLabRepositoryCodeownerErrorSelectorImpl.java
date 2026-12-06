package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeownerErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabRepositoryCodeownerErrorSelectorImpl implements GitLabRepositoryCodeownerErrorSelector {

    private final Cursor cursor;

    GitLabRepositoryCodeownerErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String code() {
        return cursor.requiredScalar("code", LeafType.STRING);
    }

    @Override
    public List<Integer> lines() {
        return cursor.requiredScalarList("lines", LeafType.INT);
    }
}
