package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAuditEventStreamingDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupAuditEventStreamingDestinationsCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupAuditEventStreamingDestinationsCreatePayloadSelectorImpl
        implements GitLabGroupAuditEventStreamingDestinationsCreatePayloadSelector {

    private final Cursor cursor;

    GitLabGroupAuditEventStreamingDestinationsCreatePayloadSelectorImpl(final Cursor cursor) {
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
            final Function<GitLabGroupAuditEventStreamingDestinationSelector, R> selection) {
        return cursor.object(
                "externalAuditEventDestination",
                child -> selection.apply(new GitLabGroupAuditEventStreamingDestinationSelectorImpl(child)));
    }
}
