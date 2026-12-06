package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLinksSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMlCandidateLinksSelectorImpl implements GitLabMlCandidateLinksSelector {

    private final Cursor cursor;

    GitLabMlCandidateLinksSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String artifactPath() {
        return cursor.scalar("artifactPath", LeafType.STRING);
    }

    @Override
    public @Nullable String showPath() {
        return cursor.scalar("showPath", LeafType.STRING);
    }
}
