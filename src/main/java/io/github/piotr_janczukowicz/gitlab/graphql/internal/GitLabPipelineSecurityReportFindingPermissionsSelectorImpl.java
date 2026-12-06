package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabPipelineSecurityReportFindingPermissionsSelectorImpl
        implements GitLabPipelineSecurityReportFindingPermissionsSelector {

    private final Cursor cursor;

    GitLabPipelineSecurityReportFindingPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminVulnerability() {
        return cursor.requiredScalar("adminVulnerability", LeafType.BOOLEAN);
    }

    @Override
    public boolean confirmVulnerability() {
        return cursor.requiredScalar("confirmVulnerability", LeafType.BOOLEAN);
    }

    @Override
    public boolean createIssue() {
        return cursor.requiredScalar("createIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean dismissVulnerability() {
        return cursor.requiredScalar("dismissVulnerability", LeafType.BOOLEAN);
    }

    @Override
    public boolean resolveVulnerability() {
        return cursor.requiredScalar("resolveVulnerability", LeafType.BOOLEAN);
    }

    @Override
    public boolean revertVulnerability() {
        return cursor.requiredScalar("revertVulnerability", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateVulnerabilitySeverity() {
        return cursor.requiredScalar("updateVulnerabilitySeverity", LeafType.BOOLEAN);
    }
}
