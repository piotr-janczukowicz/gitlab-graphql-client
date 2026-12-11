package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicyLimitsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabScanExecutionPolicyLimitsSelectorImpl implements GitLabScanExecutionPolicyLimitsSelector {

    private final Cursor cursor;

    GitLabScanExecutionPolicyLimitsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int maxActions() {
        return cursor.requiredScalar("maxActions", LeafType.INT);
    }

    @Override
    public boolean maxActiveReached() {
        return cursor.requiredScalar("maxActiveReached", LeafType.BOOLEAN);
    }

    @Override
    public int maxAllowed() {
        return cursor.requiredScalar("maxAllowed", LeafType.INT);
    }

    @Override
    public int maxSchedules() {
        return cursor.requiredScalar("maxSchedules", LeafType.INT);
    }
}
