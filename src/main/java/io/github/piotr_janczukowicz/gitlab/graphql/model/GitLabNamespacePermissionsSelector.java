package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabNamespacePermissionsSelector {

    boolean adminIssue();

    boolean adminLabel();

    boolean adminProject();

    boolean bulkAdminEpic();

    boolean createEpic();

    boolean createLabel();

    boolean createProjects();

    boolean createSavedView();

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
