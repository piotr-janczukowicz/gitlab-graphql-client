package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWikiPageVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.OffsetDateTime;
import org.jspecify.annotations.Nullable;

final class GitLabWikiPageVersionSelectorImpl implements GitLabWikiPageVersionSelector {

    private final Cursor cursor;

    GitLabWikiPageVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String authorName() {
        return cursor.scalar("authorName", LeafType.STRING);
    }

    @Override
    public @Nullable OffsetDateTime authoredDate() {
        return cursor.scalar("authoredDate", LeafType.OFFSET_DATE_TIME);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public String sha() {
        return cursor.requiredScalar("sha", LeafType.STRING);
    }
}
