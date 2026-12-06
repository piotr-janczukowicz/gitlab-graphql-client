package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaEdgeEndpointSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaNodeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitSchemaEdgeEndpointSelectorImpl implements GitLabOrbitSchemaEdgeEndpointSelector {

    private final Cursor cursor;

    GitLabOrbitSchemaEdgeEndpointSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitLabOrbitSchemaNodeSelector, R> selection) {
        return cursor.requiredObject("source", child -> selection.apply(new GitLabOrbitSchemaNodeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R target(final Function<GitLabOrbitSchemaNodeSelector, R> selection) {
        return cursor.requiredObject("target", child -> selection.apply(new GitLabOrbitSchemaNodeSelectorImpl(child)));
    }
}
