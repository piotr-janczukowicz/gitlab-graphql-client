package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseLinksSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseLinksSelectorImpl implements GitLabReleaseLinksSelector {

    private final Cursor cursor;

    GitLabReleaseLinksSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String closedIssuesUrl() {
        return cursor.scalar("closedIssuesUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String closedMergeRequestsUrl() {
        return cursor.scalar("closedMergeRequestsUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String editUrl() {
        return cursor.scalar("editUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String mergedMergeRequestsUrl() {
        return cursor.scalar("mergedMergeRequestsUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String openedIssuesUrl() {
        return cursor.scalar("openedIssuesUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String openedMergeRequestsUrl() {
        return cursor.scalar("openedMergeRequestsUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String selfUrl() {
        return cursor.scalar("selfUrl", LeafType.STRING);
    }
}
