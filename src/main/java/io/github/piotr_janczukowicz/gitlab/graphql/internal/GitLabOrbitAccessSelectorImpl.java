package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTurnOnDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitAccessSelectorImpl implements GitLabOrbitAccessSelector {

    private final Cursor cursor;

    GitLabOrbitAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabOrbitAccessReason reason() {
        return cursor.scalar("reason", LeafType.ofEnum(GitLabOrbitAccessReason::of, GitLabOrbitAccessReason.FREE_PLAN));
    }

    @Override
    public GitLabOrbitAccessState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabOrbitAccessState::of, GitLabOrbitAccessState.NOT_CONFIGURED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R trial(final Function<GitLabOrbitTrialSelector, R> selection) {
        return cursor.object("trial", child -> selection.apply(new GitLabOrbitTrialSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabOrbitTurnOnDenialReason turnOnDenialReason() {
        return cursor.scalar(
                "turnOnDenialReason",
                LeafType.ofEnum(GitLabOrbitTurnOnDenialReason::of, GitLabOrbitTurnOnDenialReason.FORBIDDEN));
    }
}
