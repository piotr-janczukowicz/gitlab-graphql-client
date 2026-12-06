package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTargetedMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabTargetedMessageSelectorImpl implements GitLabTargetedMessageSelector {

    private final Cursor cursor;

    GitLabTargetedMessageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public List<Integer> roles() {
        return cursor.requiredScalarList("roles", LeafType.INT);
    }

    @Override
    public String targetType() {
        return cursor.requiredScalar("targetType", LeafType.STRING);
    }
}
