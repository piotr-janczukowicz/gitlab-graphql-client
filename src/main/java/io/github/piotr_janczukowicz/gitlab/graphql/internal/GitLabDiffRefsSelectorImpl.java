package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDiffRefsSelectorImpl implements GitLabDiffRefsSelector {

    private final Cursor cursor;

    GitLabDiffRefsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String baseSha() {
        return cursor.scalar("baseSha", LeafType.STRING);
    }

    @Override
    public String headSha() {
        return cursor.requiredScalar("headSha", LeafType.STRING);
    }

    @Override
    public String startSha() {
        return cursor.requiredScalar("startSha", LeafType.STRING);
    }
}
