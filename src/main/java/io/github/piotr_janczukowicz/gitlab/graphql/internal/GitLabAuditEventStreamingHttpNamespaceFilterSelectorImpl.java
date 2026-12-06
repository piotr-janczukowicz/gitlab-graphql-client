package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHttpNamespaceFilterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalAuditEventDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAuditEventStreamingHttpNamespaceFilterSelectorImpl
        implements GitLabAuditEventStreamingHttpNamespaceFilterSelector {

    private final Cursor cursor;

    GitLabAuditEventStreamingHttpNamespaceFilterSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R externalAuditEventDestination(
            final Function<GitLabExternalAuditEventDestinationSelector, R> selection) {
        return cursor.requiredObject(
                "externalAuditEventDestination",
                child -> selection.apply(new GitLabExternalAuditEventDestinationSelectorImpl(child)));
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
