package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNestedEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNestedEnvironmentSelectorImpl implements GitLabNestedEnvironmentSelector {

    private final Cursor cursor;

    GitLabNestedEnvironmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabEnvironmentSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int size() {
        return cursor.requiredScalar("size", LeafType.INT);
    }
}
