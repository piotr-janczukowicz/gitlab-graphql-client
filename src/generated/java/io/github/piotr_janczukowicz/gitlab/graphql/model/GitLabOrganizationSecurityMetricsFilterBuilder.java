package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrganizationSecurityMetricsFilterBuilder {

    private List<String> projectId;
    private List<GitLabVulnerabilityReportType> reportType;
    private List<GitLabAttributeFilterInput> securityAttributesFilters;
    private List<String> trackedRefIds;

    private GitLabOrganizationSecurityMetricsFilterBuilder() {}

    public static GitLabOrganizationSecurityMetricsFilterBuilder builder() {
        return new GitLabOrganizationSecurityMetricsFilterBuilder();
    }

    public static GitLabOrganizationSecurityMetricsFilterBuilder builder(final GitLabOrganizationSecurityMetricsFilter from) {
        return new GitLabOrganizationSecurityMetricsFilterBuilder()
                .projectId(from.projectId())
                .reportType(from.reportType())
                .securityAttributesFilters(from.securityAttributesFilters())
                .trackedRefIds(from.trackedRefIds());
    }

    public GitLabOrganizationSecurityMetricsFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabOrganizationSecurityMetricsFilterBuilder reportType(final List<GitLabVulnerabilityReportType> reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabOrganizationSecurityMetricsFilterBuilder securityAttributesFilters(final List<GitLabAttributeFilterInput> securityAttributesFilters) {
        this.securityAttributesFilters = securityAttributesFilters;
        return this;
    }

    public GitLabOrganizationSecurityMetricsFilterBuilder trackedRefIds(final List<String> trackedRefIds) {
        this.trackedRefIds = trackedRefIds;
        return this;
    }

    public GitLabOrganizationSecurityMetricsFilter build() {
        return new GitLabOrganizationSecurityMetricsFilter(projectId, reportType, securityAttributesFilters, trackedRefIds);
    }
}
