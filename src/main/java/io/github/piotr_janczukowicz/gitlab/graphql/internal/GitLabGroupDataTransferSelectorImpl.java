package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEgressNodeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDataTransferSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupDataTransferSelectorImpl implements GitLabGroupDataTransferSelector {

    private final Cursor cursor;

    GitLabGroupDataTransferSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> egressNodes(
            final Paging paging, final Function<GitLabEgressNodeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "egressNodes",
                child -> selection.apply(new GitLabEgressNodeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
