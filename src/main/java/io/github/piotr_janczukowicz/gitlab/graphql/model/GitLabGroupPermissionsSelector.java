package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

public interface GitLabGroupPermissionsSelector {

    boolean adminAiCatalogItemConsumer();

    boolean adminAllResources();

    boolean adminIssue();

    boolean adminWorkItemLifecycle();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean applySecurityScanProfiles();

    boolean archiveGroup();

    boolean canLeave();

    boolean changeGroup();

    boolean createCustomEmoji();

    boolean createProjects();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createSecurityScanProfiles();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean deleteSecurityScanProfiles();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean enableDependencyFirewall();

    boolean generateDescription();

    boolean readCrmContact();

    boolean readCrmOrganization();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readCycleAnalytics();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readDora4Analytics();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readEnterpriseAiAnalytics();

    boolean readGroup();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readOrbitSetting();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readOrbitTrial();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readProAiAnalytics();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readRunnerCloudProvisioningInfo();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readSecurityResource();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readSecurityScanProfiles();

    boolean removeGroup();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean startOrbitTrial();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean updateKnowledgeGraphSetting();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean updateSecurityScanProfiles();

    boolean viewEditPage();
}
