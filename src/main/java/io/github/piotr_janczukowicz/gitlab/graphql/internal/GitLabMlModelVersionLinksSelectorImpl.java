package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlModelVersionLinksSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMlModelVersionLinksSelectorImpl implements GitLabMlModelVersionLinksSelector {

    private final Cursor cursor;

    GitLabMlModelVersionLinksSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String importPath() {
        return cursor.scalar("importPath", LeafType.STRING);
    }

    @Override
    public @Nullable String packagePath() {
        return cursor.scalar("packagePath", LeafType.STRING);
    }

    @Override
    public @Nullable String showPath() {
        return cursor.scalar("showPath", LeafType.STRING);
    }
}
