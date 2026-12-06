package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSchedulePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPipelineSchedulePermissionsSelectorImpl implements GitLabPipelineSchedulePermissionsSelector {

    private final Cursor cursor;

    GitLabPipelineSchedulePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminPipelineSchedule() {
        return cursor.requiredScalar("adminPipelineSchedule", LeafType.BOOLEAN);
    }

    @Override
    public boolean playPipelineSchedule() {
        return cursor.requiredScalar("playPipelineSchedule", LeafType.BOOLEAN);
    }

    @Deprecated(since = "15.9")
    @Override
    public boolean takeOwnershipPipelineSchedule() {
        return cursor.requiredScalar("takeOwnershipPipelineSchedule", LeafType.BOOLEAN);
    }

    @Override
    public boolean updatePipelineSchedule() {
        return cursor.requiredScalar("updatePipelineSchedule", LeafType.BOOLEAN);
    }
}
