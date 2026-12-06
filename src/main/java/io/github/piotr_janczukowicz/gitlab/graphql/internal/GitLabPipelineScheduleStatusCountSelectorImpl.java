package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleStatusCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPipelineScheduleStatusCountSelectorImpl implements GitLabPipelineScheduleStatusCountSelector {

    private final Cursor cursor;

    GitLabPipelineScheduleStatusCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int active() {
        return cursor.requiredScalar("active", LeafType.INT);
    }

    @Override
    public int inactive() {
        return cursor.requiredScalar("inactive", LeafType.INT);
    }

    @Override
    public int total() {
        return cursor.requiredScalar("total", LeafType.INT);
    }
}
