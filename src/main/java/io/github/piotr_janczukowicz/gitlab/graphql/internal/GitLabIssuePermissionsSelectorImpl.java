package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssuePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabIssuePermissionsSelectorImpl implements GitLabIssuePermissionsSelector {

    private final Cursor cursor;

    GitLabIssuePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminIssue() {
        return cursor.requiredScalar("adminIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminIssueRelation() {
        return cursor.requiredScalar("adminIssueRelation", LeafType.BOOLEAN);
    }

    @Override
    public boolean cloneIssue() {
        return cursor.requiredScalar("cloneIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean createDesign() {
        return cursor.requiredScalar("createDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean createNote() {
        return cursor.requiredScalar("createNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyDesign() {
        return cursor.requiredScalar("destroyDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean moveDesign() {
        return cursor.requiredScalar("moveDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean moveIssue() {
        return cursor.requiredScalar("moveIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean readDesign() {
        return cursor.requiredScalar("readDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean readIssue() {
        return cursor.requiredScalar("readIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean reopenIssue() {
        return cursor.requiredScalar("reopenIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateDesign() {
        return cursor.requiredScalar("updateDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateIssue() {
        return cursor.requiredScalar("updateIssue", LeafType.BOOLEAN);
    }
}
