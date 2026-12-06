package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyLocationSelectorImpl implements GitLabDependencyLocationSelector {

    private final Cursor cursor;

    GitLabDependencyLocationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean hasDependencyPaths() {
        return cursor.requiredScalar("hasDependencyPaths", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R location(final Function<GitLabLocationSelector, R> selection) {
        return cursor.object("location", child -> selection.apply(new GitLabLocationSelectorImpl(child)));
    }

    @Override
    public String occurrenceId() {
        return cursor.requiredScalar("occurrenceId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }
}
