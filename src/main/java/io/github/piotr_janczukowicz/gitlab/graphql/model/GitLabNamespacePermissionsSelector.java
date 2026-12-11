package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

public interface GitLabNamespacePermissionsSelector {

    boolean adminIssue();

    boolean adminLabel();

    boolean adminProject();

    boolean bulkAdminEpic();

    boolean createEpic();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createGovernPolicy();

    boolean createLabel();

    boolean createProjects();

    boolean createSavedView();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createSecurityPolicy();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createTestCase();

    boolean createWorkItem();

    boolean generateDescription();

    boolean importIssues();

    boolean importWorkItems();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean modifySecurityPolicy();

    boolean readCrmContact();

    boolean readCrmOrganization();

    boolean readNamespace();

    @SuppressWarnings("PMD.LinguisticNaming")
    boolean setNewWorkItemMetadata();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean updateSecurityOrchestrationPolicyProject();
}
