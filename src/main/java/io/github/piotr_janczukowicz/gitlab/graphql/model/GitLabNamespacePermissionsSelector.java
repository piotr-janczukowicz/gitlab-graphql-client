package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

public interface GitLabNamespacePermissionsSelector {

    boolean adminIssue();

    boolean adminLabel();

    boolean adminProject();

    boolean bulkAdminEpic();

    boolean createEpic();

    boolean createLabel();

    boolean createProjects();

    boolean createSavedView();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean createTestCase();

    boolean createWorkItem();

    boolean generateDescription();

    boolean importIssues();

    boolean importWorkItems();

    boolean readCrmContact();

    boolean readCrmOrganization();

    boolean readNamespace();

    @SuppressWarnings("PMD.LinguisticNaming")
    boolean setNewWorkItemMetadata();
}
