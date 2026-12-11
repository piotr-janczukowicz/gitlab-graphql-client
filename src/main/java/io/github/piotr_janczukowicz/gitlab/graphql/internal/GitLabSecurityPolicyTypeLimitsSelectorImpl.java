package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeLimitsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSecurityPolicyTypeLimitsSelectorImpl implements GitLabSecurityPolicyTypeLimitsSelector {

    private final Cursor cursor;

    GitLabSecurityPolicyTypeLimitsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean maxActiveReached() {
        return cursor.requiredScalar("maxActiveReached", LeafType.BOOLEAN);
    }

    @Override
    public int maxAllowed() {
        return cursor.requiredScalar("maxAllowed", LeafType.INT);
    }
}
