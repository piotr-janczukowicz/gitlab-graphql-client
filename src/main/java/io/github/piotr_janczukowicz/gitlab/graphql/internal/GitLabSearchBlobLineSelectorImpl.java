package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobLineSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSearchBlobLineSelectorImpl implements GitLabSearchBlobLineSelector {

    private final Cursor cursor;

    GitLabSearchBlobLineSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<List<Integer>> highlights() {
        return cursor.scalarList("highlights", LeafType.listOf(LeafType.INT));
    }

    @Override
    public @Nullable Integer lineNumber() {
        return cursor.scalar("lineNumber", LeafType.INT);
    }

    @Override
    public @Nullable String text() {
        return cursor.scalar("text", LeafType.STRING);
    }
}
