package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationFlowDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdRolloutSelectorImpl implements GitLabCdRolloutSelector {

    private final Cursor cursor;

    GitLabCdRolloutSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R application(
            final Function<GitLabCdApplicationSelector, R> selection) {
        return cursor.object("application", child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R applicationFlowDefinition(
            final Function<GitLabCdApplicationFlowDefinitionSelector, R> selection) {
        return cursor.object(
                "applicationFlowDefinition",
                child -> selection.apply(new GitLabCdApplicationFlowDefinitionSelectorImpl(child)));
    }

    @Override
    public boolean awaitingApproval() {
        return cursor.requiredScalar("awaitingApproval", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> gates(final Function<GitLabCdRolloutGateSelector, R> selection) {
        return cursor.list("gates", child -> selection.apply(new GitLabCdRolloutGateSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int iid() {
        return cursor.requiredScalar("iid", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rolloutEnvironments(
            final Paging paging, final Function<GitLabCdRolloutEnvironmentSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "rolloutEnvironments",
                child -> selection.apply(new GitLabCdRolloutEnvironmentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> List<R> rolloutSteps(final Function<GitLabCdRolloutStepSelector, R> selection) {
        return cursor.list("rolloutSteps", child -> selection.apply(new GitLabCdRolloutStepSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> rolloutTransitions(
            final Paging paging, final Function<GitLabCdRolloutTransitionSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "rolloutTransitions",
                child -> selection.apply(new GitLabCdRolloutTransitionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabCdRolloutState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitLabCdRolloutState::of, GitLabCdRolloutState.PENDING));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R triggeredByUser(
            final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("triggeredByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R versionSet(
            final Function<GitLabCdVersionSetSelector, R> selection) {
        return cursor.object("versionSet", child -> selection.apply(new GitLabCdVersionSetSelectorImpl(child)));
    }

    @Override
    public @Nullable String workflowRef() {
        return cursor.scalar("workflowRef", LeafType.STRING);
    }
}
