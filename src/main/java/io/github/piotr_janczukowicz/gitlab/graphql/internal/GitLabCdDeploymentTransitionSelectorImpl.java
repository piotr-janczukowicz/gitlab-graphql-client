package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentTransitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentTransitionState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabCdDeploymentTransitionSelectorImpl implements GitLabCdDeploymentTransitionSelector {

    private final Cursor cursor;

    GitLabCdDeploymentTransitionSelectorImpl(final Cursor cursor) {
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
    public GitLabCdDeploymentTransitionState fromState() {
        return cursor.requiredScalar(
                "fromState",
                LeafType.ofEnum(GitLabCdDeploymentTransitionState::of, GitLabCdDeploymentTransitionState.INITIAL));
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
    public @Nullable String reason() {
        return cursor.scalar("reason", LeafType.STRING);
    }

    @Override
    public GitLabCdDeploymentTransitionState toState() {
        return cursor.requiredScalar(
                "toState",
                LeafType.ofEnum(GitLabCdDeploymentTransitionState::of, GitLabCdDeploymentTransitionState.INITIAL));
    }

    @Override
    public @Nullable String triggeredBy() {
        return cursor.scalar("triggeredBy", LeafType.STRING);
    }
}
