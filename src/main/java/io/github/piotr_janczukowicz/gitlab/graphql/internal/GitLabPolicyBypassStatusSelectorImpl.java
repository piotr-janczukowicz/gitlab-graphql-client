package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyBypassStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPolicyBypassStatusSelectorImpl implements GitLabPolicyBypassStatusSelector {

    private final Cursor cursor;

    GitLabPolicyBypassStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowBypass() {
        return cursor.requiredScalar("allowBypass", LeafType.BOOLEAN);
    }

    @Override
    public boolean automaticallyBypassed() {
        return cursor.requiredScalar("automaticallyBypassed", LeafType.BOOLEAN);
    }

    @Override
    public boolean bypassed() {
        return cursor.requiredScalar("bypassed", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
