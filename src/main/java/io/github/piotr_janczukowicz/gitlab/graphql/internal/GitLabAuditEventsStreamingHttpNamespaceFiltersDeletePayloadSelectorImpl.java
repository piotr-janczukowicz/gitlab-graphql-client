package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsStreamingHttpNamespaceFiltersDeletePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabAuditEventsStreamingHttpNamespaceFiltersDeletePayloadSelectorImpl
        implements GitLabAuditEventsStreamingHttpNamespaceFiltersDeletePayloadSelector {

    private final Cursor cursor;

    GitLabAuditEventsStreamingHttpNamespaceFiltersDeletePayloadSelectorImpl(final Cursor cursor) {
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
}
