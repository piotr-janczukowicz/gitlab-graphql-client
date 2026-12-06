package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMlCandidateMetricSelectorImpl implements GitLabMlCandidateMetricSelector {

    private final Cursor cursor;

    GitLabMlCandidateMetricSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public int step() {
        return cursor.requiredScalar("step", LeafType.INT);
    }

    @Override
    public double value() {
        return cursor.requiredScalar("value", LeafType.FLOAT);
    }
}
