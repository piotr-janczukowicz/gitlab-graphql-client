package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdRolloutStepSelectorImpl implements GitLabCdRolloutStepSelector {

    private final Cursor cursor;

    GitLabCdRolloutStepSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabCdEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)));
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson params() {
        return cursor.scalar("params", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String parentPath() {
        return cursor.scalar("parentPath", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabCdRolloutStepState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabCdRolloutStepState::of, GitLabCdRolloutStepState.PENDING));
    }

    @Override
    public String stepType() {
        return cursor.requiredScalar("stepType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> steps(final Function<GitLabCdRolloutStepSelector, R> selection) {
        return cursor.list("steps", child -> selection.apply(new GitLabCdRolloutStepSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
