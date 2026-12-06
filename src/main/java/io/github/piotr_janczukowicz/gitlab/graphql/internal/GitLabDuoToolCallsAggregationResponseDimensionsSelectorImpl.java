package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl
        implements GitLabDuoToolCallsAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String event() {
        return cursor.scalar("event", LeafType.STRING);
    }

    @Override
    public @Nullable String flowType() {
        return cursor.scalar("flowType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(
            final GitLabDuoToolCallsAggregationResponseDimensionsGroupFilter filter,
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
                GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public @Nullable LocalDate timestamp(final GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "timestamp",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate timestamp() {
        return timestamp(GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String toolAccess() {
        return cursor.scalar("toolAccess", LeafType.STRING);
    }

    @Override
    public @Nullable String toolName() {
        return cursor.scalar("toolName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
