package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedContextQuotaSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityTrackedContextQuotaSelectorImpl implements GitLabSecurityTrackedContextQuotaSelector {

    private final Cursor cursor;

    GitLabSecurityTrackedContextQuotaSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean explicitlySet() {
        return cursor.requiredScalar("explicitlySet", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer limit() {
        return cursor.scalar("limit", LeafType.INT);
    }

    @Override
    public @Nullable Integer remaining() {
        return cursor.scalar("remaining", LeafType.INT);
    }

    @Override
    public int usage() {
        return cursor.requiredScalar("usage", LeafType.INT);
    }
}
