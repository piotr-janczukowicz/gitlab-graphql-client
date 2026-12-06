package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFunctionalVerificationStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabFunctionalVerificationStatusSelectorImpl implements GitLabFunctionalVerificationStatusSelector {

    private final Cursor cursor;

    GitLabFunctionalVerificationStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public GitLabFunctionalVerificationState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(GitLabFunctionalVerificationState::of, GitLabFunctionalVerificationState.NOT_RUN));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
