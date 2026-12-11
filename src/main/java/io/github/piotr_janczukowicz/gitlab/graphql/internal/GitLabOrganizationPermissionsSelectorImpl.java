package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabOrganizationPermissionsSelectorImpl implements GitLabOrganizationPermissionsSelector {

    private final Cursor cursor;

    GitLabOrganizationPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean readCiCdAnalytics() {
        return cursor.requiredScalar("readCiCdAnalytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readCycleAnalytics() {
        return cursor.requiredScalar("readCycleAnalytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readDora4Analytics() {
        return cursor.requiredScalar("readDora4Analytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readOrganization() {
        return cursor.requiredScalar("readOrganization", LeafType.BOOLEAN);
    }

    @Override
    public boolean readProAiAnalytics() {
        return cursor.requiredScalar("readProAiAnalytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean startArtifactCentralTrial() {
        return cursor.requiredScalar("startArtifactCentralTrial", LeafType.BOOLEAN);
    }
}
