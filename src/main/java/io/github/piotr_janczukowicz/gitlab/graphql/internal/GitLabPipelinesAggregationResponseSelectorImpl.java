package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDurationMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDurationQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseOutcomeRateFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseSourceRateFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseSourceRateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseTotalCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseTotalCountFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelinesAggregationResponseSelectorImpl implements GitLabPipelinesAggregationResponseSelector {

    private static final String TYPE_STRING_NON_NULL_LIST = "[String!]";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabPipelinesAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabPipelinesAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabPipelinesAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duration(
            final Function<GitLabPipelinesAggregationResponseDurationMetricsSelector, R> selection) {
        return cursor.object(
                "duration",
                child -> selection.apply(new GitLabPipelinesAggregationResponseDurationMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double durationQuantile(final GitLabPipelinesAggregationResponseDurationQuantileFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar("durationQuantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double durationQuantile() {
        return durationQuantile(GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Double outcomeRate(final GitLabPipelinesAggregationResponseOutcomeRateFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "outcomeRate", LeafType.FLOAT, Argument.of("status", TYPE_STRING_NON_NULL_LIST, filter.status()));
    }

    @Override
    public @Nullable Double outcomeRate() {
        return outcomeRate(GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Double sourceRate(final GitLabPipelinesAggregationResponseSourceRateFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "sourceRate", LeafType.FLOAT, Argument.of("source", TYPE_STRING_NON_NULL_LIST, filter.source()));
    }

    @Override
    public @Nullable Double sourceRate() {
        return sourceRate(GitLabPipelinesAggregationResponseSourceRateFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Integer totalCount(final GitLabPipelinesAggregationResponseTotalCountFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar(
                "totalCount",
                LeafType.INT,
                Argument.of("source", TYPE_STRING_NON_NULL_LIST, filter.source()),
                Argument.of("status", TYPE_STRING_NON_NULL_LIST, filter.status()));
    }

    @Override
    public @Nullable Integer totalCount() {
        return totalCount(GitLabPipelinesAggregationResponseTotalCountFilterBuilder.builder()
                .build());
    }
}
