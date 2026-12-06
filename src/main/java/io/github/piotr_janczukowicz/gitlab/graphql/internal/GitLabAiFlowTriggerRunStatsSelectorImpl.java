package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerDailyRunCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerRunStatsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFlowTriggerRunStatsSelectorImpl implements GitLabAiFlowTriggerRunStatsSelector {

    private final Cursor cursor;

    GitLabAiFlowTriggerRunStatsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> dailyVolume(
            final Function<GitLabAiFlowTriggerDailyRunCountSelector, R> selection) {
        return cursor.requiredList(
                "dailyVolume", child -> selection.apply(new GitLabAiFlowTriggerDailyRunCountSelectorImpl(child)));
    }

    @Override
    public int failedRuns() {
        return cursor.requiredScalar("failedRuns", LeafType.INT);
    }

    @Override
    public int finishedRuns() {
        return cursor.requiredScalar("finishedRuns", LeafType.INT);
    }

    @Override
    public @Nullable Double medianDurationSeconds() {
        return cursor.scalar("medianDurationSeconds", LeafType.FLOAT);
    }

    @Override
    public int stoppedRuns() {
        return cursor.requiredScalar("stoppedRuns", LeafType.INT);
    }

    @Override
    public int totalRuns() {
        return cursor.requiredScalar("totalRuns", LeafType.INT);
    }
}
