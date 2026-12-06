package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdRolloutTransitionSelectorImpl implements GitLabCdRolloutTransitionSelector {

    private final Cursor cursor;

    GitLabCdRolloutTransitionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String event() {
        return cursor.requiredScalar("event", LeafType.STRING);
    }

    @Override
    public GitLabCdRolloutTransitionState fromState() {
        return cursor.requiredScalar(
                "fromState",
                LeafType.ofEnum(GitLabCdRolloutTransitionState::of, GitLabCdRolloutTransitionState.INITIAL));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String onBehalfOf() {
        return cursor.scalar("onBehalfOf", LeafType.STRING);
    }

    @Override
    public String principal() {
        return cursor.requiredScalar("principal", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R principalUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("principalUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String reason() {
        return cursor.scalar("reason", LeafType.STRING);
    }

    @Override
    public @Nullable String resolutionReason() {
        return cursor.scalar("resolutionReason", LeafType.STRING);
    }

    @Override
    public GitLabCdRolloutTransitionState toState() {
        return cursor.requiredScalar(
                "toState", LeafType.ofEnum(GitLabCdRolloutTransitionState::of, GitLabCdRolloutTransitionState.INITIAL));
    }

    @Override
    public @Nullable String triggeredBy() {
        return cursor.scalar("triggeredBy", LeafType.STRING);
    }
}
