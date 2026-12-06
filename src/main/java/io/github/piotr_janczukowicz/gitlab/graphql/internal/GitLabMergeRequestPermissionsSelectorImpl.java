package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabMergeRequestPermissionsSelectorImpl implements GitLabMergeRequestPermissionsSelector {

    private final Cursor cursor;

    GitLabMergeRequestPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminMergeRequest() {
        return cursor.requiredScalar("adminMergeRequest", LeafType.BOOLEAN);
    }

    @Override
    public boolean canApprove() {
        return cursor.requiredScalar("canApprove", LeafType.BOOLEAN);
    }

    @Override
    public boolean canMerge() {
        return cursor.requiredScalar("canMerge", LeafType.BOOLEAN);
    }

    @Override
    public boolean cherryPickOnCurrentMergeRequest() {
        return cursor.requiredScalar("cherryPickOnCurrentMergeRequest", LeafType.BOOLEAN);
    }

    @Override
    public boolean createNote() {
        return cursor.requiredScalar("createNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean pushToSourceBranch() {
        return cursor.requiredScalar("pushToSourceBranch", LeafType.BOOLEAN);
    }

    @Override
    public boolean readMergeRequest() {
        return cursor.requiredScalar("readMergeRequest", LeafType.BOOLEAN);
    }

    @Override
    public boolean removeSourceBranch() {
        return cursor.requiredScalar("removeSourceBranch", LeafType.BOOLEAN);
    }

    @Override
    public boolean revertOnCurrentMergeRequest() {
        return cursor.requiredScalar("revertOnCurrentMergeRequest", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateMergeRequest() {
        return cursor.requiredScalar("updateMergeRequest", LeafType.BOOLEAN);
    }
}
