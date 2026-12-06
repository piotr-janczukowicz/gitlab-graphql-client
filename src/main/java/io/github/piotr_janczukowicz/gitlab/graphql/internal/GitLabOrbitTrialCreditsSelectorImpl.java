package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitTrialCreditsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitTrialCreditsSelectorImpl implements GitLabOrbitTrialCreditsSelector {

    private final Cursor cursor;

    GitLabOrbitTrialCreditsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double remaining() {
        return cursor.scalar("remaining", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double total() {
        return cursor.scalar("total", LeafType.FLOAT);
    }
}
