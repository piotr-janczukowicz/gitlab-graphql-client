package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventStreamingDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventStreamingDestinationsUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabInstanceAuditEventStreamingDestinationsUpdatePayloadSelectorImpl
        implements GitLabInstanceAuditEventStreamingDestinationsUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabInstanceAuditEventStreamingDestinationsUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R externalAuditEventDestination(
            final Function<GitLabInstanceAuditEventStreamingDestinationSelector, R> selection) {
        return cursor.object(
                "externalAuditEventDestination",
                child -> selection.apply(new GitLabInstanceAuditEventStreamingDestinationSelectorImpl(child)));
    }
}
