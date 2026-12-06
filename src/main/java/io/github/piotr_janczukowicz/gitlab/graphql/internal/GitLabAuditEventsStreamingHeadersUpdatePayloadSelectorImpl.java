package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHeaderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsStreamingHeadersUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabAuditEventsStreamingHeadersUpdatePayloadSelectorImpl
        implements GitLabAuditEventsStreamingHeadersUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAuditEventsStreamingHeadersUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R header(
            final Function<GitLabAuditEventStreamingHeaderSelector, R> selection) {
        return cursor.object(
                "header", child -> selection.apply(new GitLabAuditEventStreamingHeaderSelectorImpl(child)));
    }
}
