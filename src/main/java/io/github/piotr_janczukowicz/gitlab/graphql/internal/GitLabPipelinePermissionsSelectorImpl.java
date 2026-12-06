package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPipelinePermissionsSelectorImpl implements GitLabPipelinePermissionsSelector {

    private final Cursor cursor;

    GitLabPipelinePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminPipeline() {
        return cursor.requiredScalar("adminPipeline", LeafType.BOOLEAN);
    }

    @Override
    public boolean cancelPipeline() {
        return cursor.requiredScalar("cancelPipeline", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyPipeline() {
        return cursor.requiredScalar("destroyPipeline", LeafType.BOOLEAN);
    }

    @Override
    public boolean updatePipeline() {
        return cursor.requiredScalar("updatePipeline", LeafType.BOOLEAN);
    }
}
