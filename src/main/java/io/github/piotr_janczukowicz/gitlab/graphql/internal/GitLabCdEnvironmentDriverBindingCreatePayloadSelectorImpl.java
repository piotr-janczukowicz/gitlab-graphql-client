package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentDriverBindingCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentDriverBindingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdEnvironmentDriverBindingCreatePayloadSelectorImpl
        implements GitLabCdEnvironmentDriverBindingCreatePayloadSelector {

    private final Cursor cursor;

    GitLabCdEnvironmentDriverBindingCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environmentDriverBinding(
            final Function<GitLabCdEnvironmentDriverBindingSelector, R> selection) {
        return cursor.object(
                "environmentDriverBinding",
                child -> selection.apply(new GitLabCdEnvironmentDriverBindingSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
