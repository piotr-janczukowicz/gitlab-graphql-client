package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdRolloutGateSelectorImpl implements GitLabCdRolloutGateSelector {

    private final Cursor cursor;

    GitLabCdRolloutGateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public @Nullable String reason() {
        return cursor.scalar("reason", LeafType.STRING);
    }

    @Override
    public @Nullable String resolutionReason() {
        return cursor.scalar("resolutionReason", LeafType.STRING);
    }

    @Override
    public @Nullable Instant resolvedAt() {
        return cursor.scalar("resolvedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R resolvedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("resolvedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public GitLabCdRolloutGateState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabCdRolloutGateState::of, GitLabCdRolloutGateState.PENDING));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R step(final Function<GitLabCdRolloutStepSelector, R> selection) {
        return cursor.object("step", child -> selection.apply(new GitLabCdRolloutStepSelectorImpl(child)));
    }
}
