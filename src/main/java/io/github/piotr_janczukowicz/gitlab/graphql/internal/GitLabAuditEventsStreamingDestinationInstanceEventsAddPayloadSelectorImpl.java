package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsStreamingDestinationInstanceEventsAddPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabAuditEventsStreamingDestinationInstanceEventsAddPayloadSelectorImpl
        implements GitLabAuditEventsStreamingDestinationInstanceEventsAddPayloadSelector {

    private final Cursor cursor;

    GitLabAuditEventsStreamingDestinationInstanceEventsAddPayloadSelectorImpl(final Cursor cursor) {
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
    public List<String> eventTypeFilters() {
        return cursor.scalarList("eventTypeFilters", LeafType.STRING);
    }
}
