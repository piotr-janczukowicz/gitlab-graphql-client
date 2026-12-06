package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl
        implements GitLabDuoUsageEventsAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String event() {
        return cursor.scalar("event", LeafType.STRING);
    }

    @Override
    public @Nullable String feature() {
        return cursor.scalar("feature", LeafType.STRING);
    }

    @Override
    public @Nullable String flowType() {
        return cursor.scalar("flowType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(
            final GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilter filter,
            final Function<GitLabGroupSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "group",
                child -> selection.apply(new GitLabGroupSelectorImpl(child)),
                Argument.of("depth", "Int", filter.depth()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return group(
                GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable LocalDate timestamp(
            final GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "timestamp",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate timestamp() {
        return timestamp(GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
