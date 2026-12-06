package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRecentlyViewedItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRecentlyViewedItemUnionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRecentlyViewedItemSelectorImpl implements GitLabRecentlyViewedItemSelector {

    private final Cursor cursor;

    GitLabRecentlyViewedItemSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R item(final Function<GitLabRecentlyViewedItemUnionSelector, R> selection) {
        return cursor.requiredObject(
                "item", child -> selection.apply(new GitLabRecentlyViewedItemUnionSelectorImpl(child)));
    }

    @Override
    public Instant viewedAt() {
        return cursor.requiredScalar("viewedAt", LeafType.INSTANT);
    }
}
