package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSoftwareFactorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabWorkItemSoftwareFactorySelectorImpl implements GitLabWorkItemSoftwareFactorySelector {

    private final Cursor cursor;

    GitLabWorkItemSoftwareFactorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean canSend() {
        return cursor.requiredScalar("canSend", LeafType.BOOLEAN);
    }

    @Override
    public boolean inFactory() {
        return cursor.requiredScalar("inFactory", LeafType.BOOLEAN);
    }

    @Override
    public List<String> stages() {
        return cursor.requiredScalarList("stages", LeafType.STRING);
    }
}
