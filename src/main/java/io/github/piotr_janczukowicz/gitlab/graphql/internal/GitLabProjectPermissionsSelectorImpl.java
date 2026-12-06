package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabProjectPermissionsSelectorImpl implements GitLabProjectPermissionsSelector {

    private final Cursor cursor;

    GitLabProjectPermissionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean adminAiCatalogItem() {
        return cursor.requiredScalar("adminAiCatalogItem", LeafType.BOOLEAN);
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
    public boolean adminOperations() {
        return cursor.requiredScalar("adminOperations", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminPathLocks() {
        return cursor.requiredScalar("adminPathLocks", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminProject() {
        return cursor.requiredScalar("adminProject", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminRemoteMirror() {
        return cursor.requiredScalar("adminRemoteMirror", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminWiki() {
        return cursor.requiredScalar("adminWiki", LeafType.BOOLEAN);
    }

    @Override
    public boolean adminWorkItemLifecycle() {
        return cursor.requiredScalar("adminWorkItemLifecycle", LeafType.BOOLEAN);
    }

    @Override
    public boolean archiveProject() {
        return cursor.requiredScalar("archiveProject", LeafType.BOOLEAN);
    }

    @Override
    public boolean canLeave() {
        return cursor.requiredScalar("canLeave", LeafType.BOOLEAN);
    }

    @Override
    public boolean changeNamespace() {
        return cursor.requiredScalar("changeNamespace", LeafType.BOOLEAN);
    }

    @Override
    public boolean changeVisibilityLevel() {
        return cursor.requiredScalar("changeVisibilityLevel", LeafType.BOOLEAN);
    }

    @Override
    public boolean createAiCatalogItemConsumer() {
        return cursor.requiredScalar("createAiCatalogItemConsumer", LeafType.BOOLEAN);
    }

    @Override
    public boolean createDeployment() {
        return cursor.requiredScalar("createDeployment", LeafType.BOOLEAN);
    }

    @Override
    public boolean createDesign() {
        return cursor.requiredScalar("createDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean createIssue() {
        return cursor.requiredScalar("createIssue", LeafType.BOOLEAN);
    }

    @Override
    public boolean createLabel() {
        return cursor.requiredScalar("createLabel", LeafType.BOOLEAN);
    }

    @Override
    public boolean createMergeRequestFrom() {
        return cursor.requiredScalar("createMergeRequestFrom", LeafType.BOOLEAN);
    }

    @Override
    public boolean createMergeRequestIn() {
        return cursor.requiredScalar("createMergeRequestIn", LeafType.BOOLEAN);
    }

    @Override
    public boolean createPages() {
        return cursor.requiredScalar("createPages", LeafType.BOOLEAN);
    }

    @Override
    public boolean createPathLock() {
        return cursor.requiredScalar("createPathLock", LeafType.BOOLEAN);
    }

    @Override
    public boolean createPipeline() {
        return cursor.requiredScalar("createPipeline", LeafType.BOOLEAN);
    }

    @Override
    public boolean createPipelineSchedule() {
        return cursor.requiredScalar("createPipelineSchedule", LeafType.BOOLEAN);
    }

    @Override
    public boolean createSnippet() {
        return cursor.requiredScalar("createSnippet", LeafType.BOOLEAN);
    }

    @Override
    public boolean createWiki() {
        return cursor.requiredScalar("createWiki", LeafType.BOOLEAN);
    }

    @Override
    public boolean createWorkItem() {
        return cursor.requiredScalar("createWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean deletePathLock() {
        return cursor.requiredScalar("deletePathLock", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyDesign() {
        return cursor.requiredScalar("destroyDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyPages() {
        return cursor.requiredScalar("destroyPages", LeafType.BOOLEAN);
    }

    @Override
    public boolean destroyWiki() {
        return cursor.requiredScalar("destroyWiki", LeafType.BOOLEAN);
    }

    @Override
    public boolean downloadCode() {
        return cursor.requiredScalar("downloadCode", LeafType.BOOLEAN);
    }

    @Override
    public boolean downloadWikiCode() {
        return cursor.requiredScalar("downloadWikiCode", LeafType.BOOLEAN);
    }

    @Override
    public boolean forkProject() {
        return cursor.requiredScalar("forkProject", LeafType.BOOLEAN);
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
    public boolean moveDesign() {
        return cursor.requiredScalar("moveDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean pushCode() {
        return cursor.requiredScalar("pushCode", LeafType.BOOLEAN);
    }

    @Override
    public boolean pushToDeleteProtectedBranch() {
        return cursor.requiredScalar("pushToDeleteProtectedBranch", LeafType.BOOLEAN);
    }

    @Override
    public boolean readAiCatalogItem() {
        return cursor.requiredScalar("readAiCatalogItem", LeafType.BOOLEAN);
    }

    @Override
    public boolean readAiCatalogItemConsumer() {
        return cursor.requiredScalar("readAiCatalogItemConsumer", LeafType.BOOLEAN);
    }

    @Override
    public boolean readCommitStatus() {
        return cursor.requiredScalar("readCommitStatus", LeafType.BOOLEAN);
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
    public boolean readDesign() {
        return cursor.requiredScalar("readDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean readDora4Analytics() {
        return cursor.requiredScalar("readDora4Analytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readEnvironment() {
        return cursor.requiredScalar("readEnvironment", LeafType.BOOLEAN);
    }

    @Override
    public boolean readMergeRequest() {
        return cursor.requiredScalar("readMergeRequest", LeafType.BOOLEAN);
    }

    @Override
    public boolean readPagesContent() {
        return cursor.requiredScalar("readPagesContent", LeafType.BOOLEAN);
    }

    @Override
    public boolean readPathLocks() {
        return cursor.requiredScalar("readPathLocks", LeafType.BOOLEAN);
    }

    @Override
    public boolean readProAiAnalytics() {
        return cursor.requiredScalar("readProAiAnalytics", LeafType.BOOLEAN);
    }

    @Override
    public boolean readProject() {
        return cursor.requiredScalar("readProject", LeafType.BOOLEAN);
    }

    @Override
    public boolean readProjectComponentUsages() {
        return cursor.requiredScalar("readProjectComponentUsages", LeafType.BOOLEAN);
    }

    @Override
    public boolean readProjectMember() {
        return cursor.requiredScalar("readProjectMember", LeafType.BOOLEAN);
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
    public boolean readWiki() {
        return cursor.requiredScalar("readWiki", LeafType.BOOLEAN);
    }

    @Override
    public boolean removeForkProject() {
        return cursor.requiredScalar("removeForkProject", LeafType.BOOLEAN);
    }

    @Override
    public boolean removePages() {
        return cursor.requiredScalar("removePages", LeafType.BOOLEAN);
    }

    @Override
    public boolean removeProject() {
        return cursor.requiredScalar("removeProject", LeafType.BOOLEAN);
    }

    @Override
    public boolean renameProject() {
        return cursor.requiredScalar("renameProject", LeafType.BOOLEAN);
    }

    @Override
    public boolean requestAccess() {
        return cursor.requiredScalar("requestAccess", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateDesign() {
        return cursor.requiredScalar("updateDesign", LeafType.BOOLEAN);
    }

    @Override
    public boolean updatePages() {
        return cursor.requiredScalar("updatePages", LeafType.BOOLEAN);
    }

    @Override
    public boolean updateWiki() {
        return cursor.requiredScalar("updateWiki", LeafType.BOOLEAN);
    }

    @Override
    public boolean uploadFile() {
        return cursor.requiredScalar("uploadFile", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewEditPage() {
        return cursor.requiredScalar("viewEditPage", LeafType.BOOLEAN);
    }
}
