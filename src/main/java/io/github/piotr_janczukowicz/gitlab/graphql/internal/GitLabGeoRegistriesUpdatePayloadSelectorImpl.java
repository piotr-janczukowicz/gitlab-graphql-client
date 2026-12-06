package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistriesUpdatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRegistrableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGeoRegistriesUpdatePayloadSelectorImpl implements GitLabGeoRegistriesUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabGeoRegistriesUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R registry(final Function<GitLabRegistrableSelector, R> selection) {
        return cursor.object("registry", child -> selection.apply(new GitLabRegistrableSelectorImpl(child)));
    }
}
