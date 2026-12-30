package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemPermissionsSelectorImpl implements GitLabWorkItemPermissionsSelector {

    private final Cursor cursor;

    GitLabWorkItemPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "19.7")
    @Override
    public boolean adminParentLink() {
        return cursor.requiredScalar("adminParentLink", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminWorkItem() {
        return cursor.requiredScalar("adminWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminWorkItemLink() {
        return cursor.requiredScalar("adminWorkItemLink", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean blockedWorkItems() {
        return cursor.scalar("blockedWorkItems", LeafType.BOOLEAN);
    }

    @Override
    public boolean cloneWorkItem() {
        return cursor.requiredScalar("cloneWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean createNote() {
        return cursor.requiredScalar("createNote", LeafType.BOOLEAN);
    }

    @Override
    public boolean createWorkItemDecision() {
        return cursor.requiredScalar("createWorkItemDecision", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteWorkItem() {
        return cursor.requiredScalar("deleteWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean generateWorkItemAgentPlan() {
        return cursor.requiredScalar("generateWorkItemAgentPlan", LeafType.BOOLEAN);
    }

    @Override
    public boolean markNoteAsInternal() {
        return cursor.requiredScalar("markNoteAsInternal", LeafType.BOOLEAN);
    }

    @Override
    public boolean moveWorkItem() {
        return cursor.requiredScalar("moveWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean readWorkItem() {
        return cursor.requiredScalar("readWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean reportSpam() {
        return cursor.requiredScalar("reportSpam", LeafType.BOOLEAN);
    }

    @Override
    public boolean setWorkItemMetadata() {
        return cursor.requiredScalar("setWorkItemMetadata", LeafType.BOOLEAN);
    }

    @Override
    public boolean summarizeComments() {
        return cursor.requiredScalar("summarizeComments", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateWorkItem() {
        return cursor.requiredScalar("updateWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateWorkItemHierarchy() {
        return cursor.requiredScalar("updateWorkItemHierarchy", LeafType.BOOLEAN);
    }
}
