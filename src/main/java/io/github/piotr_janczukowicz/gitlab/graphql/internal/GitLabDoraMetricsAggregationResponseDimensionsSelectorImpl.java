package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsDateFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsGroupFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl
        implements GitLabDoraMetricsAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate date(final GitLabDoraMetricsAggregationResponseDimensionsDateFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "date",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate date() {
        return date(GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder.builder()
                .build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabEnvironmentSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(
            final GitLabDoraMetricsAggregationResponseDimensionsGroupFilter filter,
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
                GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }
}
