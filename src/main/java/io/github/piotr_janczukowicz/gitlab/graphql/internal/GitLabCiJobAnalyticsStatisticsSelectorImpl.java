package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDurationStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsRateFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsRateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsJobStatus;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobAnalyticsStatisticsSelectorImpl implements GitLabCiJobAnalyticsStatisticsSelector {

    private final Cursor cursor;

    GitLabCiJobAnalyticsStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger count(final GitLabCiJobAnalyticsStatisticsCountFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "count",
                LeafType.BIG_INTEGER,
                Argument.of(
                        "status",
                        "PipelineAnalyticsJobStatus",
                        filter.status(),
                        GitLabPipelineAnalyticsJobStatus::value));
    }

    @Override
    public @Nullable BigInteger count() {
        return count(GitLabCiJobAnalyticsStatisticsCountFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R durationStatistics(
            final Function<GitLabCiDurationStatisticsSelector, R> selection) {
        return cursor.object(
                "durationStatistics", child -> selection.apply(new GitLabCiDurationStatisticsSelectorImpl(child)));
    }

    @Override
    public @Nullable Double rate(final GitLabCiJobAnalyticsStatisticsRateFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "rate",
                LeafType.FLOAT,
                Argument.of(
                        "status",
                        "PipelineAnalyticsJobStatus",
                        filter.status(),
                        GitLabPipelineAnalyticsJobStatus::value));
    }

    @Override
    public @Nullable Double rate() {
        return rate(GitLabCiJobAnalyticsStatisticsRateFilterBuilder.builder().build());
    }
}
