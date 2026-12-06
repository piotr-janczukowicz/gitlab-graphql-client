package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceKpiTrendPointSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabAiGovernanceKpiTrendPointSelectorImpl implements GitLabAiGovernanceKpiTrendPointSelector {

    private final Cursor cursor;

    GitLabAiGovernanceKpiTrendPointSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant bucketStart() {
        return cursor.requiredScalar("bucketStart", LeafType.INSTANT);
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }
}
