package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceHierarchySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceHierarchyUnitsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceHierarchyUnitsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceUnitSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkforceHierarchySelectorImpl implements GitLabWorkforceHierarchySelector {

    private final Cursor cursor;

    GitLabWorkforceHierarchySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> units(
            final String type,
            final Paging paging,
            final GitLabWorkforceHierarchyUnitsFilter filter,
            final Function<GitLabWorkforceUnitSelector, R> selection) {
        requireNonNull(type, "type");
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "units",
                child -> selection.apply(new GitLabWorkforceUnitSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("type", "String!", type),
                Argument.of("ids", "[WorkforceUnitID!]", filter.ids()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> units(
            final String type, final Paging paging, final Function<GitLabWorkforceUnitSelector, R> selection) {
        return units(
                type,
                paging,
                GitLabWorkforceHierarchyUnitsFilterBuilder.builder().build(),
                selection);
    }
}
