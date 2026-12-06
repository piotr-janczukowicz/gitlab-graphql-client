package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabPipelineSecurityReportFindingPermissionsSelector {

    boolean adminVulnerability();

    boolean confirmVulnerability();

    boolean createIssue();

    boolean dismissVulnerability();

    boolean resolveVulnerability();

    boolean revertVulnerability();

    boolean updateVulnerabilitySeverity();
}
