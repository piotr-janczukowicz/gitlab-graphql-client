package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsStartedAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelinesAggregationResponseDimensionsSelectorImpl
        implements GitLabPipelinesAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabPipelinesAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate finishedAt(final GitLabPipelinesAggregationResponseDimensionsFinishedAtFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "finishedAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate finishedAt() {
        return finishedAt(GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String ref() {
        return cursor.scalar("ref", LeafType.STRING);
    }

    @Override
    public @Nullable String source() {
        return cursor.scalar("source", LeafType.STRING);
    }

    @Override
    public @Nullable LocalDate startedAt(final GitLabPipelinesAggregationResponseDimensionsStartedAtFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "startedAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate startedAt() {
        return startedAt(GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String status() {
        return cursor.scalar("status", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
