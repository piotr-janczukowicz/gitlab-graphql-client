package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityRefsUntrackPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityRefsUntrackPayloadSelectorImpl implements GitLabSecurityRefsUntrackPayloadSelector {

    private final Cursor cursor;

    GitLabSecurityRefsUntrackPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public List<String> untrackedRefIds() {
        return cursor.scalarList("untrackedRefIds", LeafType.STRING);
    }
}
