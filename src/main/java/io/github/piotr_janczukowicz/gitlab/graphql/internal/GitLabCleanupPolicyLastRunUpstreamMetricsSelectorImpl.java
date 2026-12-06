package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCleanupPolicyLastRunUpstreamMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;

final class GitLabCleanupPolicyLastRunUpstreamMetricsSelectorImpl
        implements GitLabCleanupPolicyLastRunUpstreamMetricsSelector {

    private final Cursor cursor;

    GitLabCleanupPolicyLastRunUpstreamMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int deletedEntriesCount() {
        return cursor.requiredScalar("deletedEntriesCount", LeafType.INT);
    }

    @Override
    public BigInteger deletedSize() {
        return cursor.requiredScalar("deletedSize", LeafType.BIG_INTEGER);
    }
}
