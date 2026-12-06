package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCleanupPolicyLastRunDetailedMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCleanupPolicyLastRunUpstreamMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCleanupPolicyLastRunDetailedMetricsSelectorImpl
        implements GitLabCleanupPolicyLastRunDetailedMetricsSelector {

    private final Cursor cursor;

    GitLabCleanupPolicyLastRunDetailedMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R container(
            final Function<GitLabCleanupPolicyLastRunUpstreamMetricsSelector, R> selection) {
        return cursor.object(
                "container",
                child -> selection.apply(new GitLabCleanupPolicyLastRunUpstreamMetricsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R maven(
            final Function<GitLabCleanupPolicyLastRunUpstreamMetricsSelector, R> selection) {
        return cursor.object(
                "maven", child -> selection.apply(new GitLabCleanupPolicyLastRunUpstreamMetricsSelectorImpl(child)));
    }
}
