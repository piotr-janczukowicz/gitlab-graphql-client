package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerDailyRunCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;

final class GitLabAiFlowTriggerDailyRunCountSelectorImpl implements GitLabAiFlowTriggerDailyRunCountSelector {

    private final Cursor cursor;

    GitLabAiFlowTriggerDailyRunCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public LocalDate date() {
        return cursor.requiredScalar("date", LeafType.LOCAL_DATE);
    }

    @Override
    public int runs() {
        return cursor.requiredScalar("runs", LeafType.INT);
    }
}
