package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentTransitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdDeploymentSelectorImpl implements GitLabCdDeploymentSelector {

    private final Cursor cursor;

    GitLabCdDeploymentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deploymentTransitions(
            final Paging paging, final Function<GitLabCdDeploymentTransitionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "deploymentTransitions",
                child -> selection.apply(new GitLabCdDeploymentTransitionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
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
    public <R extends @Nullable Object> @Nullable R rolloutEnvironment(
            final Function<GitLabCdRolloutEnvironmentSelector, R> selection) {
        return cursor.object(
                "rolloutEnvironment", child -> selection.apply(new GitLabCdRolloutEnvironmentSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R service(final Function<GitLabCdServiceSelector, R> selection) {
        return cursor.object("service", child -> selection.apply(new GitLabCdServiceSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabCdDeploymentState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabCdDeploymentState::of, GitLabCdDeploymentState.PENDING));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
