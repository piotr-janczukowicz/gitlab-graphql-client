package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineExecutionProjectScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineExecutionProjectScheduleSelectorImpl
        implements GitLabPipelineExecutionProjectScheduleSelector {

    private final Cursor cursor;

    GitLabPipelineExecutionProjectScheduleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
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
    public @Nullable Instant snoozedUntil() {
        return cursor.scalar("snoozedUntil", LeafType.INSTANT);
    }

    @Override
    public int timeWindowSeconds() {
        return cursor.requiredScalar("timeWindowSeconds", LeafType.INT);
    }
}
