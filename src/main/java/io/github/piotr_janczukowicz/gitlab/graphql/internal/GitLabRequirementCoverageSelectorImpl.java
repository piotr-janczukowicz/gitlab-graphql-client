package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementCoverageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabRequirementCoverageSelectorImpl implements GitLabRequirementCoverageSelector {

    private final Cursor cursor;

    GitLabRequirementCoverageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int failed() {
        return cursor.requiredScalar("failed", LeafType.INT);
    }

    @Override
    public int notApplicable() {
        return cursor.requiredScalar("notApplicable", LeafType.INT);
    }

    @Override
    public int passed() {
        return cursor.requiredScalar("passed", LeafType.INT);
    }

    @Override
    public int pending() {
        return cursor.requiredScalar("pending", LeafType.INT);
    }
}
