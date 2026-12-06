package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabStandardsAdherenceChecksStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabStandardsAdherenceChecksStatusSelectorImpl implements GitLabStandardsAdherenceChecksStatusSelector {

    private final Cursor cursor;

    GitLabStandardsAdherenceChecksStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int checksCompleted() {
        return cursor.requiredScalar("checksCompleted", LeafType.INT);
    }

    @Override
    public Instant startedAt() {
        return cursor.requiredScalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public int totalChecks() {
        return cursor.requiredScalar("totalChecks", LeafType.INT);
    }
}
