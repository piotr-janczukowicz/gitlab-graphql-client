package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSoftwareFactoryStageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabProjectSoftwareFactoryStageSelectorImpl implements GitLabProjectSoftwareFactoryStageSelector {

    private final Cursor cursor;

    GitLabProjectSoftwareFactoryStageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public String status() {
        return cursor.requiredScalar("status", LeafType.STRING);
    }
}
