package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScheduleTestRunState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyScheduleTestRunSelectorImpl implements GitLabPolicyScheduleTestRunSelector {

    private final Cursor cursor;

    GitLabPolicyScheduleTestRunSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean completed() {
        return cursor.requiredScalar("completed", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer duration() {
        return cursor.scalar("duration", LeafType.INT);
    }

    @Override
    public @Nullable String errorMessage() {
        return cursor.scalar("errorMessage", LeafType.STRING);
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("pipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabPolicyScheduleTestRunState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(GitLabPolicyScheduleTestRunState::of, GitLabPolicyScheduleTestRunState.PENDING));
    }
}
