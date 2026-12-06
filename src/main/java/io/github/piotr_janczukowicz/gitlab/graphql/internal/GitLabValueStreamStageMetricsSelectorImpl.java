package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageItemsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsItemsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsItemsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamStageSeriesSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamStageMetricsSelectorImpl implements GitLabValueStreamStageMetricsSelector {

    private final Cursor cursor;

    GitLabValueStreamStageMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R average(
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return cursor.object(
                "average", child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R count(
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return cursor.object(
                "count", child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> items(
            final Paging paging,
            final GitLabValueStreamStageMetricsItemsFilter filter,
            final Function<GitLabValueStreamStageItemsSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "items",
                child -> selection.apply(new GitLabValueStreamStageItemsSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("sort", "ValueStreamStageItemSort", filter.sort(), GitLabValueStreamStageItemSort::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> items(
            final Paging paging, final Function<GitLabValueStreamStageItemsSelector, R> selection) {
        return items(
                paging,
                GitLabValueStreamStageMetricsItemsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R median(
            final Function<GitLabValueStreamAnalyticsMetricSelector, R> selection) {
        return cursor.object(
                "median", child -> selection.apply(new GitLabValueStreamAnalyticsMetricSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R series(final Function<GitLabValueStreamStageSeriesSelector, R> selection) {
        return cursor.requiredObject(
                "series", child -> selection.apply(new GitLabValueStreamStageSeriesSelectorImpl(child)));
    }
}
