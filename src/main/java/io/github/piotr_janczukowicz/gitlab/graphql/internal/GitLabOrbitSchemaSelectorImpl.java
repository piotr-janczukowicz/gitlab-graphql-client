package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaEdgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaNodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitSchemaSelectorImpl implements GitLabOrbitSchemaSelector {

    private final Cursor cursor;

    GitLabOrbitSchemaSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> edges(
            final Paging paging, final Function<GitLabOrbitSchemaEdgeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "edges",
                child -> selection.apply(new GitLabOrbitSchemaEdgeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> nodes(
            final Paging paging, final Function<GitLabOrbitSchemaNodeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "nodes",
                child -> selection.apply(new GitLabOrbitSchemaNodeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
