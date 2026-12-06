package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAgentPlatformSessionsAggregationResponseSelectorImpl
        implements GitLabAgentPlatformSessionsAggregationResponseSelector {

    private final Cursor cursor;

    GitLabAgentPlatformSessionsAggregationResponseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double completionRate() {
        return cursor.scalar("completionRate", LeafType.FLOAT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dimensions(
            final Function<GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector, R> selection) {
        return cursor.object(
                "dimensions",
                child -> selection.apply(
                        new GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duration(
            final Function<GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelector, R> selection) {
        return cursor.object(
                "duration",
                child -> selection.apply(
                        new GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double durationQuantile(
            final GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("durationQuantile", LeafType.FLOAT, Argument.of("quantile", "Float", filter.quantile()));
    }

    @Override
    public @Nullable Double durationQuantile() {
        return durationQuantile(GitLabAgentPlatformSessionsAggregationResponseDurationQuantileFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable Integer featuresCount() {
        return cursor.scalar("featuresCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer finishedCount() {
        return cursor.scalar("finishedCount", LeafType.INT);
    }

    @Override
    public @Nullable Double meanDuration() {
        return cursor.scalar("meanDuration", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer totalCount() {
        return cursor.scalar("totalCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer usersCount() {
        return cursor.scalar("usersCount", LeafType.INT);
    }
}
