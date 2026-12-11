package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDoraMetricsAggregationResponseSelectorImpl implements GitLabDoraMetricsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabDoraMetricsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double changeFailureRate() {
        return cursor.scalar("changeFailureRate", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer deploymentCountSum() {
        return cursor.scalar("deploymentCountSum", LeafType.INT);
    }

    @Override
    public @Nullable Double deploymentFrequency() {
        return cursor.scalar("deploymentFrequency", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabDoraMetricsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(new GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double leadTimeForChangesQuantile(
            final GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "leadTimeForChangesQuantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double leadTimeForChangesQuantile() {
        return leadTimeForChangesQuantile(
                GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder.builder()
                        .build());
    }

    @Override
    public @Nullable Double timeToRestoreServiceQuantile(
            final GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "timeToRestoreServiceQuantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double timeToRestoreServiceQuantile() {
        return timeToRestoreServiceQuantile(
                GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder.builder()
                        .build());
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }
}
