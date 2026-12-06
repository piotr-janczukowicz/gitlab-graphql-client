package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsStreamingInstanceHeaderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsStreamingInstanceHeadersCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabAuditEventsStreamingInstanceHeadersCreatePayloadSelectorImpl
        implements GitLabAuditEventsStreamingInstanceHeadersCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAuditEventsStreamingInstanceHeadersCreatePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabAuditEventsStreamingInstanceHeaderSelector, R> selection) {
        return cursor.object(
                "header", child -> selection.apply(new GitLabAuditEventsStreamingInstanceHeaderSelectorImpl(child)));
    }
}
