package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionDistributionSliceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabAiGovernanceSessionDistributionSliceSelectorImpl
        implements GitLabAiGovernanceSessionDistributionSliceSelector {

    private final Cursor cursor;

    GitLabAiGovernanceSessionDistributionSliceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int developers() {
        return cursor.requiredScalar("developers", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int sessions() {
        return cursor.requiredScalar("sessions", LeafType.INT);
    }
}
