package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdRolloutEnvironmentSelectorImpl implements GitLabCdRolloutEnvironmentSelector {

    private final Cursor cursor;

    GitLabCdRolloutEnvironmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deployments(
            final Paging paging, final Function<GitLabCdDeploymentSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "deployments",
                child -> selection.apply(new GitLabCdDeploymentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabCdEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)));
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
    public int position() {
        return cursor.requiredScalar("position", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rollout(final Function<GitLabCdRolloutSelector, R> selection) {
        return cursor.object("rollout", child -> selection.apply(new GitLabCdRolloutSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabCdRolloutEnvironmentState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabCdRolloutEnvironmentState::of, GitLabCdRolloutEnvironmentState.PENDING));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
