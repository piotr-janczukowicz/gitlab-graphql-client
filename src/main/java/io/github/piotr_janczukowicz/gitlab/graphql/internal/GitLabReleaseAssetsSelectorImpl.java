package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseSourceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseAssetsSelectorImpl implements GitLabReleaseAssetsSelector {

    private final Cursor cursor;

    GitLabReleaseAssetsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> links(
            final Paging paging, final Function<GitLabReleaseAssetLinkSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "links",
                child -> selection.apply(new GitLabReleaseAssetLinkSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sources(
            final Paging paging, final Function<GitLabReleaseSourceSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "sources",
                child -> selection.apply(new GitLabReleaseSourceSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
