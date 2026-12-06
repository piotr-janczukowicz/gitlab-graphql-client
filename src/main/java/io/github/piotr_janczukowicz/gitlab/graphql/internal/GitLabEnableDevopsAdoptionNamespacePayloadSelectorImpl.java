package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionEnabledNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnableDevopsAdoptionNamespacePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEnableDevopsAdoptionNamespacePayloadSelectorImpl
        implements GitLabEnableDevopsAdoptionNamespacePayloadSelector {

    private final Cursor cursor;

    GitLabEnableDevopsAdoptionNamespacePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enabledNamespace(
            final Function<GitLabDevopsAdoptionEnabledNamespaceSelector, R> selection) {
        return cursor.object(
                "enabledNamespace",
                child -> selection.apply(new GitLabDevopsAdoptionEnabledNamespaceSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
