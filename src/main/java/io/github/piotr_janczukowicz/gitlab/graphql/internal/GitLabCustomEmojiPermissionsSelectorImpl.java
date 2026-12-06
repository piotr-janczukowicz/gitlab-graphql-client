package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomEmojiPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabCustomEmojiPermissionsSelectorImpl implements GitLabCustomEmojiPermissionsSelector {

    private final Cursor cursor;

    GitLabCustomEmojiPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean createCustomEmoji() {
        return cursor.requiredScalar("createCustomEmoji", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteCustomEmoji() {
        return cursor.requiredScalar("deleteCustomEmoji", LeafType.BOOLEAN);
    }

    @Override
    public boolean readCustomEmoji() {
        return cursor.requiredScalar("readCustomEmoji", LeafType.BOOLEAN);
    }
}
