package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorFrequencySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabSentryErrorFrequencySelectorImpl implements GitLabSentryErrorFrequencySelector {

    private final Cursor cursor;

    GitLabSentryErrorFrequencySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public Instant time() {
        return cursor.requiredScalar("time", LeafType.INSTANT);
    }
}
