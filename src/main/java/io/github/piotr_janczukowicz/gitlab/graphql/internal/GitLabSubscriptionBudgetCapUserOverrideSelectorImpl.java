package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionBudgetCapUserOverrideSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionBudgetCapUserOverrideSelectorImpl
        implements GitLabSubscriptionBudgetCapUserOverrideSelector {

    private final Cursor cursor;

    GitLabSubscriptionBudgetCapUserOverrideSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double cap() {
        return cursor.requiredScalar("cap", LeafType.FLOAT);
    }

    @Override
    public boolean capEnabled() {
        return cursor.requiredScalar("capEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Double dailyCap() {
        return cursor.scalar("dailyCap", LeafType.FLOAT);
    }

    @Override
    public @Nullable Boolean dailyCapEnabled() {
        return cursor.scalar("dailyCapEnabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
