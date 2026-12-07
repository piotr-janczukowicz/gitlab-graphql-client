package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDuoWorkflowPermissionsSelectorImpl implements GitLabDuoWorkflowPermissionsSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean deleteDuoWorkflow() {
        return cursor.requiredScalar("deleteDuoWorkflow", LeafType.BOOLEAN);
    }

    @Override
    public boolean readDuoWorkflow() {
        return cursor.requiredScalar("readDuoWorkflow", LeafType.BOOLEAN);
    }

    @Override
    public boolean restartDuoWorkflow() {
        return cursor.requiredScalar("restartDuoWorkflow", LeafType.BOOLEAN);
    }

    @Override
    public boolean resumeDuoWorkflow() {
        return cursor.requiredScalar("resumeDuoWorkflow", LeafType.BOOLEAN);
    }

    @Override
    public boolean sendDuoWorkflowMessage() {
        return cursor.requiredScalar("sendDuoWorkflowMessage", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateDuoWorkflow() {
        return cursor.requiredScalar("updateDuoWorkflow", LeafType.BOOLEAN);
    }
}
