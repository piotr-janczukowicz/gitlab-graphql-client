package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceKpiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceKpiTrendPointSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceKpiSelectorImpl implements GitLabAiGovernanceKpiSelector {

    private final Cursor cursor;

    GitLabAiGovernanceKpiSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> cumulativeTrend(
            final Function<GitLabAiGovernanceKpiTrendPointSelector, R> selection) {
        return cursor.list(
                "cumulativeTrend", child -> selection.apply(new GitLabAiGovernanceKpiTrendPointSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer previousCount() {
        return cursor.scalar("previousCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> trend(
            final Function<GitLabAiGovernanceKpiTrendPointSelector, R> selection) {
        return cursor.list("trend", child -> selection.apply(new GitLabAiGovernanceKpiTrendPointSelectorImpl(child)));
    }
}
