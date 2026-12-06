package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoToolCallsAggregationResponseSelectorImpl implements GitLabDuoToolCallsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabDuoToolCallsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabDuoToolCallsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer readOnlySessionsCount() {
        return cursor.scalar("readOnlySessionsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer sessionsCount() {
        return cursor.scalar("sessionsCount", LeafType.INT);
    }

    @Override
    public @Nullable Double successRate() {
        return cursor.scalar("successRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer usersCount() {
        return cursor.scalar("usersCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer writeSessionsCount() {
        return cursor.scalar("writeSessionsCount", LeafType.INT);
    }
}
