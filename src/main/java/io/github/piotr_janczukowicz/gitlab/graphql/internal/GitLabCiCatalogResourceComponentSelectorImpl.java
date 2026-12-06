package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsSpecSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogResourceComponentSelectorImpl implements GitLabCiCatalogResourceComponentSelector {

    private final Cursor cursor;

    GitLabCiCatalogResourceComponentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String includePath() {
        return cursor.scalar("includePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> inputs(final Function<GitLabCiInputsSpecSelector, R> selection) {
        return cursor.list("inputs", child -> selection.apply(new GitLabCiInputsSpecSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer last30DayUsageCount() {
        return cursor.scalar("last30DayUsageCount", LeafType.INT);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }
}
