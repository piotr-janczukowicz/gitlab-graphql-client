package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleLastRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFlowScheduleTypeSelectorImpl implements GitLabAiFlowScheduleTypeSelector {

    private final Cursor cursor;

    GitLabAiFlowScheduleTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public int consecutiveFailureCount() {
        return cursor.requiredScalar("consecutiveFailureCount", LeafType.INT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String cron() {
        return cursor.requiredScalar("cron", LeafType.STRING);
    }

    @Override
    public String cronTimezone() {
        return cursor.requiredScalar("cronTimezone", LeafType.STRING);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R flowTrigger(final Function<GitLabAiFlowTriggerTypeSelector, R> selection) {
        return cursor.requiredObject(
                "flowTrigger", child -> selection.apply(new GitLabAiFlowTriggerTypeSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastRun(
            final Function<GitLabAiFlowScheduleLastRunSelector, R> selection) {
        return cursor.object("lastRun", child -> selection.apply(new GitLabAiFlowScheduleLastRunSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant nextRunAt() {
        return cursor.scalar("nextRunAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
