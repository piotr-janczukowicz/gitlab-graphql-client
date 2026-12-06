package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

public interface GitLabProjectPermissionsSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean adminAiCatalogItem();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean adminAiCatalogItemConsumer();

    boolean adminAllResources();

    boolean adminIssue();

    boolean adminOperations();

    boolean adminPathLocks();

    boolean adminProject();

    boolean adminRemoteMirror();

    boolean adminWiki();

    boolean adminWorkItemLifecycle();

    boolean archiveProject();

    boolean canLeave();

    boolean changeNamespace();

    boolean changeVisibilityLevel();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createAiCatalogItemConsumer();

    boolean createDeployment();

    boolean createDesign();

    boolean createIssue();

    boolean createLabel();

    boolean createMergeRequestFrom();

    boolean createMergeRequestIn();

    boolean createPages();

    boolean createPathLock();

    boolean createPipeline();

    boolean createPipelineSchedule();

    boolean createSnippet();

    boolean createWiki();

    boolean createWorkItem();

    boolean deletePathLock();

    boolean destroyDesign();

    boolean destroyPages();

    boolean destroyWiki();

    boolean downloadCode();

    boolean downloadWikiCode();

    boolean forkProject();

    boolean generateDescription();

    boolean importIssues();

    boolean moveDesign();

    boolean pushCode();

    boolean pushToDeleteProtectedBranch();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readAiCatalogItem();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readAiCatalogItemConsumer();

    boolean readCommitStatus();

    boolean readCrmContact();

    boolean readCrmOrganization();

    boolean readCycleAnalytics();

    boolean readDesign();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readDora4Analytics();

    boolean readEnvironment();

    boolean readMergeRequest();

    boolean readPagesContent();

    boolean readPathLocks();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readProAiAnalytics();

    boolean readProject();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readProjectComponentUsages();

    boolean readProjectMember();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readRunnerCloudProvisioningInfo();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readSecurityResource();

    boolean readWiki();

    boolean removeForkProject();

    boolean removePages();

    boolean removeProject();

    boolean renameProject();

    boolean requestAccess();

    boolean updateDesign();

    boolean updatePages();

    boolean updateWiki();

    boolean uploadFile();

    boolean viewEditPage();
}
