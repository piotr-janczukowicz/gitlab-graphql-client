package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupSecurityMetricsFilterBuilder {

    private List<String> projectId;
    private List<GitLabVulnerabilityReportType> reportType;
    private List<GitLabAttributeFilterInput> securityAttributesFilters;
    private List<String> trackedRefIds;

    private GitLabGroupSecurityMetricsFilterBuilder() {}

    public static GitLabGroupSecurityMetricsFilterBuilder builder() {
        return new GitLabGroupSecurityMetricsFilterBuilder();
    }

    public static GitLabGroupSecurityMetricsFilterBuilder builder(final GitLabGroupSecurityMetricsFilter from) {
        return new GitLabGroupSecurityMetricsFilterBuilder()
                .projectId(from.projectId())
                .reportType(from.reportType())
                .securityAttributesFilters(from.securityAttributesFilters())
                .trackedRefIds(from.trackedRefIds());
    }

    public GitLabGroupSecurityMetricsFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabGroupSecurityMetricsFilterBuilder reportType(final List<GitLabVulnerabilityReportType> reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabGroupSecurityMetricsFilterBuilder securityAttributesFilters(final List<GitLabAttributeFilterInput> securityAttributesFilters) {
        this.securityAttributesFilters = securityAttributesFilters;
        return this;
    }

    public GitLabGroupSecurityMetricsFilterBuilder trackedRefIds(final List<String> trackedRefIds) {
        this.trackedRefIds = trackedRefIds;
        return this;
    }

    public GitLabGroupSecurityMetricsFilter build() {
        return new GitLabGroupSecurityMetricsFilter(projectId, reportType, securityAttributesFilters, trackedRefIds);
    }
}
