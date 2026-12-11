package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCoverageCountersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabTriageAndRemediationCoverageCountersSelectorImpl
        implements GitLabTriageAndRemediationCoverageCountersSelector {

    private final Cursor cursor;

    GitLabTriageAndRemediationCoverageCountersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int autoCount() {
        return cursor.requiredScalar("autoCount", LeafType.INT);
    }

    @Override
    public int enabledCount() {
        return cursor.requiredScalar("enabledCount", LeafType.INT);
    }

    @Override
    public int flowMissingCount() {
        return cursor.requiredScalar("flowMissingCount", LeafType.INT);
    }

    @Override
    public int needsAttentionCount() {
        return cursor.requiredScalar("needsAttentionCount", LeafType.INT);
    }

    @Override
    public int notEnabledCount() {
        return cursor.requiredScalar("notEnabledCount", LeafType.INT);
    }
}
