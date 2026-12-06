package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAggregationPeriod;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsPeriodSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineAnalyticsSelectorImpl implements GitLabPipelineAnalyticsSelector {

    private final Cursor cursor;

    GitLabPipelineAnalyticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aggregate(
            final Function<GitLabPipelineAnalyticsPeriodSelector, R> selection) {
        return cursor.object(
                "aggregate", child -> selection.apply(new GitLabPipelineAnalyticsPeriodSelectorImpl(child)));
    }

    @Override
    public List<String> monthPipelinesLabels() {
        return cursor.scalarList("monthPipelinesLabels", LeafType.STRING);
    }

    @Override
    public List<Integer> monthPipelinesSuccessful() {
        return cursor.scalarList("monthPipelinesSuccessful", LeafType.INT);
    }

    @Override
    public List<Integer> monthPipelinesTotals() {
        return cursor.scalarList("monthPipelinesTotals", LeafType.INT);
    }

    @Override
    public List<String> pipelineTimesLabels() {
        return cursor.scalarList("pipelineTimesLabels", LeafType.STRING);
    }

    @Override
    public List<Integer> pipelineTimesValues() {
        return cursor.scalarList("pipelineTimesValues", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> timeSeries(
            final GitLabAnalyticsAggregationPeriod period,
            final Function<GitLabPipelineAnalyticsPeriodSelector, R> selection) {
        requireNonNull(period, "period");
        return cursor.list(
                "timeSeries",
                child -> selection.apply(new GitLabPipelineAnalyticsPeriodSelectorImpl(child)),
                Argument.of("period", "AnalyticsAggregationPeriod!", period, GitLabAnalyticsAggregationPeriod::value));
    }

    @Override
    public List<String> weekPipelinesLabels() {
        return cursor.scalarList("weekPipelinesLabels", LeafType.STRING);
    }

    @Override
    public List<Integer> weekPipelinesSuccessful() {
        return cursor.scalarList("weekPipelinesSuccessful", LeafType.INT);
    }

    @Override
    public List<Integer> weekPipelinesTotals() {
        return cursor.scalarList("weekPipelinesTotals", LeafType.INT);
    }

    @Override
    public List<String> yearPipelinesLabels() {
        return cursor.scalarList("yearPipelinesLabels", LeafType.STRING);
    }

    @Override
    public List<Integer> yearPipelinesSuccessful() {
        return cursor.scalarList("yearPipelinesSuccessful", LeafType.INT);
    }

    @Override
    public List<Integer> yearPipelinesTotals() {
        return cursor.scalarList("yearPipelinesTotals", LeafType.INT);
    }
}
