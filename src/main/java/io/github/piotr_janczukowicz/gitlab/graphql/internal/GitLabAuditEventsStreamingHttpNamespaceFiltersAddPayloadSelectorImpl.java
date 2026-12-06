package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHttpNamespaceFilterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelectorImpl
        implements GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelector {

    private final Cursor cursor;

    GitLabAuditEventsStreamingHttpNamespaceFiltersAddPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R namespaceFilter(
            final Function<GitLabAuditEventStreamingHttpNamespaceFilterSelector, R> selection) {
        return cursor.object(
                "namespaceFilter",
                child -> selection.apply(new GitLabAuditEventStreamingHttpNamespaceFilterSelectorImpl(child)));
    }
}
