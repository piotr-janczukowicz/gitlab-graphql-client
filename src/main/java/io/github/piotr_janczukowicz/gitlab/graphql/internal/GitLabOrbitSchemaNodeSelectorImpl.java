package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaDisplaySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaDomainSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaNodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaPropertySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitSchemaNodeSelectorImpl implements GitLabOrbitSchemaNodeSelector {

    private final Cursor cursor;

    GitLabOrbitSchemaNodeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R display(
            final Function<GitLabOrbitSchemaDisplaySelector, R> selection) {
        return cursor.object("display", child -> selection.apply(new GitLabOrbitSchemaDisplaySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R domain(final Function<GitLabOrbitSchemaDomainSelector, R> selection) {
        return cursor.requiredObject(
                "domain", child -> selection.apply(new GitLabOrbitSchemaDomainSelectorImpl(child)));
    }

    @Override
    public @Nullable String labelProperty() {
        return cursor.scalar("labelProperty", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String primaryKey() {
        return cursor.scalar("primaryKey", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> properties(
            final Paging paging, final Function<GitLabOrbitSchemaPropertySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "properties",
                child -> selection.apply(new GitLabOrbitSchemaPropertySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
