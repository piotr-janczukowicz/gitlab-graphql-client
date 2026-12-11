package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespacePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabNamespacePermissionsSelectorImpl implements GitLabNamespacePermissionsSelector {

    private final Cursor cursor;

    GitLabNamespacePermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminIssue() {
        return cursor.requiredScalar("adminIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminLabel() {
        return cursor.requiredScalar("adminLabel", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminProject() {
        return cursor.requiredScalar("adminProject", LeafType.BOOLEAN);
    }

    @Override
    public boolean bulkAdminEpic() {
        return cursor.requiredScalar("bulkAdminEpic", LeafType.BOOLEAN);
    }

    @Override
    public boolean createEpic() {
        return cursor.requiredScalar("createEpic", LeafType.BOOLEAN);
    }

    @Override
    public boolean createGovernPolicy() {
        return cursor.requiredScalar("createGovernPolicy", LeafType.BOOLEAN);
    }

    @Override
    public boolean createLabel() {
        return cursor.requiredScalar("createLabel", LeafType.BOOLEAN);
    }

    @Override
    public boolean createProjects() {
        return cursor.requiredScalar("createProjects", LeafType.BOOLEAN);
    }

    @Override
    public boolean createSavedView() {
        return cursor.requiredScalar("createSavedView", LeafType.BOOLEAN);
    }

    @Override
    public boolean createSecurityPolicy() {
        return cursor.requiredScalar("createSecurityPolicy", LeafType.BOOLEAN);
    }

    @Override
    public boolean createTestCase() {
        return cursor.requiredScalar("createTestCase", LeafType.BOOLEAN);
    }

    @Override
    public boolean createWorkItem() {
        return cursor.requiredScalar("createWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean generateDescription() {
        return cursor.requiredScalar("generateDescription", LeafType.BOOLEAN);
    }

    @Override
    public boolean importIssues() {
        return cursor.requiredScalar("importIssues", LeafType.BOOLEAN);
    }

    @Override
    public boolean importWorkItems() {
        return cursor.requiredScalar("importWorkItems", LeafType.BOOLEAN);
    }

    @Override
    public boolean modifySecurityPolicy() {
        return cursor.requiredScalar("modifySecurityPolicy", LeafType.BOOLEAN);
    }

    @Override
    public boolean readCrmContact() {
        return cursor.requiredScalar("readCrmContact", LeafType.BOOLEAN);
    }

    @Override
    public boolean readCrmOrganization() {
        return cursor.requiredScalar("readCrmOrganization", LeafType.BOOLEAN);
    }

    @Override
    public boolean readNamespace() {
        return cursor.requiredScalar("readNamespace", LeafType.BOOLEAN);
    }

    @Override
    public boolean setNewWorkItemMetadata() {
        return cursor.requiredScalar("setNewWorkItemMetadata", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateSecurityOrchestrationPolicyProject() {
        return cursor.requiredScalar("updateSecurityOrchestrationPolicyProject", LeafType.BOOLEAN);
    }
}
