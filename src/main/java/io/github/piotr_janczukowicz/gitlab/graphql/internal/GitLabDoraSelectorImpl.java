package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricBucketingInterval;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDoraSelectorImpl implements GitLabDoraSelector {

    private final Cursor cursor;

    GitLabDoraSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> metrics(
            final GitLabDoraMetricsFilter filter, final Function<GitLabDoraMetricSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.list(
                "metrics",
                child -> selection.apply(new GitLabDoraMetricSelectorImpl(child)),
                Argument.of("startDate", "Date", filter.startDate()),
                Argument.of("endDate", "Date", filter.endDate()),
                Argument.of(
                        "interval",
                        "DoraMetricBucketingInterval",
                        filter.interval(),
                        GitLabDoraMetricBucketingInterval::value),
                Argument.of(
                        "environmentTiers",
                        "[DeploymentTier!]",
                        filter.environmentTiers(),
                        GitLabDeploymentTier::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> metrics(final Function<GitLabDoraMetricSelector, R> selection) {
        return metrics(GitLabDoraMetricsFilterBuilder.builder().build(), selection);
    }
}
