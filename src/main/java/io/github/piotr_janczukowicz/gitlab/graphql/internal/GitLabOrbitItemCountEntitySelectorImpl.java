package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountEntitySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitItemCountEntitySelectorImpl implements GitLabOrbitItemCountEntitySelector {

    private final Cursor cursor;

    GitLabOrbitItemCountEntitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger count() {
        return cursor.scalar("count", LeafType.BIG_INTEGER);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
