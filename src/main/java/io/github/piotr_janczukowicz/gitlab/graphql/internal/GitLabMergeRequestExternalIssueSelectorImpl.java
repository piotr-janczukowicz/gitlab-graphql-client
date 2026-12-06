package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestExternalIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestExternalIssueSelectorImpl implements GitLabMergeRequestExternalIssueSelector {

    private final Cursor cursor;

    GitLabMergeRequestExternalIssueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String reference() {
        return cursor.requiredScalar("reference", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String webUrl() {
        return cursor.scalar("webUrl", LeafType.STRING);
    }
}
