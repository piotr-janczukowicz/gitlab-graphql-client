package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventNamespaceFilterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventStreamingDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabInstanceAuditEventNamespaceFilterSelectorImpl
        implements GitLabInstanceAuditEventNamespaceFilterSelector {

    private final Cursor cursor;

    GitLabInstanceAuditEventNamespaceFilterSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R externalStreamingDestination(
            final Function<GitLabInstanceAuditEventStreamingDestinationSelector, R> selection) {
        return cursor.requiredObject(
                "externalStreamingDestination",
                child -> selection.apply(new GitLabInstanceAuditEventStreamingDestinationSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.requiredObject("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }
}
