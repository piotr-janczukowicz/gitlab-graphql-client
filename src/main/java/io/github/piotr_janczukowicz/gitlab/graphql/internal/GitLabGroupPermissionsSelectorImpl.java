package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabGroupPermissionsSelectorImpl implements GitLabGroupPermissionsSelector {

    private final Cursor cursor;

    GitLabGroupPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminAiCatalogItemConsumer() {
        return cursor.requiredScalar("adminAiCatalogItemConsumer", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminAllResources() {
        return cursor.requiredScalar("adminAllResources", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminIssue() {
        return cursor.requiredScalar("adminIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminWorkItemLifecycle() {
        return cursor.requiredScalar("adminWorkItemLifecycle", LeafType.BOOLEAN);
    }

    @Override
    public boolean applySecurityScanProfiles() {
        return cursor.requiredScalar("applySecurityScanProfiles", LeafType.BOOLEAN);
    }

    @Override
    public boolean archiveGroup() {
        return cursor.requiredScalar("archiveGroup", LeafType.BOOLEAN);
    }

    @Override
    public boolean canLeave() {
        return cursor.requiredScalar("canLeave", LeafType.BOOLEAN);
    }

    @Override
    public boolean changeGroup() {
        return cursor.requiredScalar("changeGroup", LeafType.BOOLEAN);
    }

    @Override
    public boolean createCustomEmoji() {
        return cursor.requiredScalar("createCustomEmoji", LeafType.BOOLEAN);
    }

    @Override
    public boolean createProjects() {
        return cursor.requiredScalar("createProjects", LeafType.BOOLEAN);
    }

    @Override
    public boolean createSecurityScanProfiles() {
        return cursor.requiredScalar("createSecurityScanProfiles", LeafType.BOOLEAN);
    }

    @Override
    public boolean deleteSecurityScanProfiles() {
        return cursor.requiredScalar("deleteSecurityScanProfiles", LeafType.BOOLEAN);
    }

    @Override
    public boolean enableDependencyFirewall() {
        return cursor.requiredScalar("enableDependencyFirewall", LeafType.BOOLEAN);
    }

    @Override
    public boolean generateDescription() {
        return cursor.requiredScalar("generateDescription", LeafType.BOOLEAN);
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
    public boolean readCycleAnalytics() {
        return cursor.requiredScalar("readCycleAnalytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readDora4Analytics() {
        return cursor.requiredScalar("readDora4Analytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readEnterpriseAiAnalytics() {
        return cursor.requiredScalar("readEnterpriseAiAnalytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readGroup() {
        return cursor.requiredScalar("readGroup", LeafType.BOOLEAN);
    }

    @Override
    public boolean readOrbitSetting() {
        return cursor.requiredScalar("readOrbitSetting", LeafType.BOOLEAN);
    }

    @Override
    public boolean readOrbitTrial() {
        return cursor.requiredScalar("readOrbitTrial", LeafType.BOOLEAN);
    }

    @Override
    public boolean readProAiAnalytics() {
        return cursor.requiredScalar("readProAiAnalytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readRunnerCloudProvisioningInfo() {
        return cursor.requiredScalar("readRunnerCloudProvisioningInfo", LeafType.BOOLEAN);
    }

    @Override
    public boolean readSecurityResource() {
        return cursor.requiredScalar("readSecurityResource", LeafType.BOOLEAN);
    }

    @Override
    public boolean readSecurityScanProfiles() {
        return cursor.requiredScalar("readSecurityScanProfiles", LeafType.BOOLEAN);
    }

    @Override
    public boolean removeGroup() {
        return cursor.requiredScalar("removeGroup", LeafType.BOOLEAN);
    }

    @Override
    public boolean startOrbitTrial() {
        return cursor.requiredScalar("startOrbitTrial", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateKnowledgeGraphSetting() {
        return cursor.requiredScalar("updateKnowledgeGraphSetting", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateSecurityScanProfiles() {
        return cursor.requiredScalar("updateSecurityScanProfiles", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewEditPage() {
        return cursor.requiredScalar("viewEditPage", LeafType.BOOLEAN);
    }
}
