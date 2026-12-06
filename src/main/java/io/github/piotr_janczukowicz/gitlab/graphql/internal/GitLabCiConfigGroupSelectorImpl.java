package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabCiConfigGroupSelectorImpl implements GitLabCiConfigGroupSelector {

    private final Cursor cursor;

    GitLabCiConfigGroupSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> jobs(
            final Paging paging, final Function<GitLabCiConfigJobSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "jobs",
                child -> selection.apply(new GitLabCiConfigJobSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Integer size() {
        return cursor.scalar("size", LeafType.INT);
    }
}
