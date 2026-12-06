package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQueryComplexitySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabQueryComplexitySelectorImpl implements GitLabQueryComplexitySelector {

    private final Cursor cursor;

    GitLabQueryComplexitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer limit() {
        return cursor.scalar("limit", LeafType.INT);
    }

    @Override
    public @Nullable Integer score() {
        return cursor.scalar("score", LeafType.INT);
    }
}
