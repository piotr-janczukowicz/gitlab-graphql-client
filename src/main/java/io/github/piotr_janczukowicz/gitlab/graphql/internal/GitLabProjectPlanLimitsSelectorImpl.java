package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectPlanLimitsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabProjectPlanLimitsSelectorImpl implements GitLabProjectPlanLimitsSelector {

    private final Cursor cursor;

    GitLabProjectPlanLimitsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer ciPipelineSchedules() {
        return cursor.scalar("ciPipelineSchedules", LeafType.INT);
    }
}
