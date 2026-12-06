package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDedicatedHostedRunnerFiltersSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDeletedRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiDedicatedHostedRunnerFiltersSelectorImpl implements GitLabCiDedicatedHostedRunnerFiltersSelector {

    private final Cursor cursor;

    GitLabCiDedicatedHostedRunnerFiltersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> deletedRunners(
            final Paging paging, final Function<GitLabCiDeletedRunnerSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "deletedRunners",
                child -> selection.apply(new GitLabCiDeletedRunnerSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> runners(
            final Paging paging, final Function<GitLabCiRunnerSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "runners",
                child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public List<Integer> years() {
        return cursor.scalarList("years", LeafType.INT);
    }
}
