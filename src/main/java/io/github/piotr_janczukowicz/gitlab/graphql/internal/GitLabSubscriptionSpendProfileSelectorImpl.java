package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionSpendProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionSpendProfileSelectorImpl implements GitLabSubscriptionSpendProfileSelector {

    private final Cursor cursor;

    GitLabSubscriptionSpendProfileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isDefault() {
        return cursor.requiredScalar("isDefault", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Double sharedCap() {
        return cursor.scalar("sharedCap", LeafType.FLOAT);
    }

    @Override
    public boolean sharedCapEnabled() {
        return cursor.requiredScalar("sharedCapEnabled", LeafType.BOOLEAN);
    }
}
