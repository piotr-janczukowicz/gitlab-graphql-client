package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDurationStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsPeriodCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsPeriodCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsPeriodSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineAnalyticsPeriodSelectorImpl implements GitLabPipelineAnalyticsPeriodSelector {

    private final Cursor cursor;

    GitLabPipelineAnalyticsPeriodSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger count(final GitLabPipelineAnalyticsPeriodCountFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "count",
                LeafType.BIG_INTEGER,
                Argument.of(
                        "status",
                        "PipelineAnalyticsJobStatus!",
                        filter.status(),
                        GitLabPipelineAnalyticsJobStatus::value));
    }

    @Override
    public @Nullable BigInteger count() {
        return count(GitLabPipelineAnalyticsPeriodCountFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R durationStatistics(
            final Function<GitLabCiDurationStatisticsSelector, R> selection) {
        return cursor.object(
                "durationStatistics", child -> selection.apply(new GitLabCiDurationStatisticsSelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate label() {
        return cursor.scalar("label", LeafType.LOCAL_DATE);
    }
}
