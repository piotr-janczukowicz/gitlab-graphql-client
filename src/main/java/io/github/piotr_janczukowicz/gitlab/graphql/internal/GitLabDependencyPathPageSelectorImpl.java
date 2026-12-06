package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathEdgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathPageInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathPageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyPathPageSelectorImpl implements GitLabDependencyPathPageSelector {

    private final Cursor cursor;

    GitLabDependencyPathPageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> edges(final Function<GitLabDependencyPathEdgeSelector, R> selection) {
        return cursor.requiredList("edges", child -> selection.apply(new GitLabDependencyPathEdgeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> nodes(final Function<GitLabDependencyPathSelector, R> selection) {
        return cursor.requiredList("nodes", child -> selection.apply(new GitLabDependencyPathSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R pageInfo(final Function<GitLabDependencyPathPageInfoSelector, R> selection) {
        return cursor.requiredObject(
                "pageInfo", child -> selection.apply(new GitLabDependencyPathPageInfoSelectorImpl(child)));
    }
}
