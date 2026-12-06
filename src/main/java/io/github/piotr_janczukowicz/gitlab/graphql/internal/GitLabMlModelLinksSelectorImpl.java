package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelLinksSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMlModelLinksSelectorImpl implements GitLabMlModelLinksSelector {

    private final Cursor cursor;

    GitLabMlModelLinksSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String showPath() {
        return cursor.scalar("showPath", LeafType.STRING);
    }
}
