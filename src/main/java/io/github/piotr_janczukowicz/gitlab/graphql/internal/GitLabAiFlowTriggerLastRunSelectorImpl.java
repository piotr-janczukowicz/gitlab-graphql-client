package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerLastRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerRunStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabAiFlowTriggerLastRunSelectorImpl implements GitLabAiFlowTriggerLastRunSelector {

    private final Cursor cursor;

    GitLabAiFlowTriggerLastRunSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String error() {
        return cursor.scalar("error", LeafType.STRING);
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public boolean fromSchedule() {
        return cursor.requiredScalar("fromSchedule", LeafType.BOOLEAN);
    }

    @Override
    public Instant startedAt() {
        return cursor.requiredScalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabAiFlowTriggerRunStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabAiFlowTriggerRunStatus::of, GitLabAiFlowTriggerRunStatus.PENDING));
    }
}
