package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaEdgeEndpointSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaEdgeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitSchemaEdgeSelectorImpl implements GitLabOrbitSchemaEdgeSelector {

    private final Cursor cursor;

    GitLabOrbitSchemaEdgeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> endpoints(
            final Paging paging, final Function<GitLabOrbitSchemaEdgeEndpointSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "endpoints",
                child -> selection.apply(new GitLabOrbitSchemaEdgeEndpointSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
