package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresencePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabDuoWorkflowAgentPresencePermissionsSelectorImpl
        implements GitLabDuoWorkflowAgentPresencePermissionsSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowAgentPresencePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean readDuoWorkflow() {
        return cursor.requiredScalar("readDuoWorkflow", LeafType.BOOLEAN);
    }
}
