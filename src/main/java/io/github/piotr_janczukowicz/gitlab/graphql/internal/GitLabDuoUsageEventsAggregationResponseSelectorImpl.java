package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseTotalCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoUsageEventsAggregationResponseSelectorImpl
        implements GitLabDuoUsageEventsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabDuoUsageEventsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabDuoUsageEventsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer featuresCount() {
        return cursor.scalar("featuresCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer previousPeriodUsersCount() {
        return cursor.scalar("previousPeriodUsersCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer returningUsersCount() {
        return cursor.scalar("returningUsersCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalCount(final GitLabDuoUsageEventsAggregationResponseTotalCountFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("totalCount", LeafType.INT, Argument.of("event", "[String!]", filter.event()));
    }

    @Override
    public @Nullable Integer totalCount() {
        return totalCount(GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Integer usersCount() {
        return cursor.scalar("usersCount", LeafType.INT);
    }
}
