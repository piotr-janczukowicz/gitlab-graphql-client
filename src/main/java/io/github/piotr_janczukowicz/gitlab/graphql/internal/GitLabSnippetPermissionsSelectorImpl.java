package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabSnippetPermissionsSelectorImpl implements GitLabSnippetPermissionsSelector {

    private final Cursor cursor;

    GitLabSnippetPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminSnippet() {
        return cursor.requiredScalar("adminSnippet", LeafType.BOOLEAN);
    }

    @Override
    public boolean awardEmoji() {
        return cursor.requiredScalar("awardEmoji", LeafType.BOOLEAN);
    }

    @Override
    public boolean createNote() {
        return cursor.requiredScalar("createNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteSnippet() {
        return cursor.requiredScalar("deleteSnippet", LeafType.BOOLEAN);
    }

    @Override
    public boolean readSnippet() {
        return cursor.requiredScalar("readSnippet", LeafType.BOOLEAN);
    }

    @Override
    public boolean reportSnippet() {
        return cursor.requiredScalar("reportSnippet", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateSnippet() {
        return cursor.requiredScalar("updateSnippet", LeafType.BOOLEAN);
    }
}
