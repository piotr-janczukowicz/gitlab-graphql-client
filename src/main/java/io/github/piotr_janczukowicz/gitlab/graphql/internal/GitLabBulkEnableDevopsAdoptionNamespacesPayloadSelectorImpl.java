package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelectorImpl
        implements GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelector {

    private final Cursor cursor;

    GitLabBulkEnableDevopsAdoptionNamespacesPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> enabledNamespaces(
            final Function<GitLabDevopsAdoptionEnabledNamespaceSelector, R> selection) {
        return cursor.list(
                "enabledNamespaces",
                child -> selection.apply(new GitLabDevopsAdoptionEnabledNamespaceSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
