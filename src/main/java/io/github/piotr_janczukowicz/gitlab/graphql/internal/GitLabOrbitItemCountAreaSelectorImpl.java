package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemCountAreaSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitItemTypeCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrbitItemCountAreaSelectorImpl implements GitLabOrbitItemCountAreaSelector {

    private final Cursor cursor;

    GitLabOrbitItemCountAreaSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> itemTypes(
            final Function<GitLabOrbitItemTypeCountSelector, R> selection) {
        return cursor.list("itemTypes", child -> selection.apply(new GitLabOrbitItemTypeCountSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
