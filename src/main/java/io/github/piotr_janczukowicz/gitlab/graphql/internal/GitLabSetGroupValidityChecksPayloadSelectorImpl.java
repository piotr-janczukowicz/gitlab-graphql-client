package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSetGroupValidityChecksPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSetGroupValidityChecksPayloadSelectorImpl implements GitLabSetGroupValidityChecksPayloadSelector {

    private final Cursor cursor;

    GitLabSetGroupValidityChecksPayloadSelectorImpl(final Cursor cursor) {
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
    public boolean validityChecksEnabled() {
        return cursor.requiredScalar("validityChecksEnabled", LeafType.BOOLEAN);
    }
}
