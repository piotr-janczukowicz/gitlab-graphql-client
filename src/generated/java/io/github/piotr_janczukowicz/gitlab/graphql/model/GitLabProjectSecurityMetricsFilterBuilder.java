package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectSecurityMetricsFilterBuilder {

    private List<String> projectId;
    private List<GitLabVulnerabilityReportType> reportType;
    private List<GitLabAttributeFilterInput> securityAttributesFilters;
    private List<String> trackedRefIds;

    private GitLabProjectSecurityMetricsFilterBuilder() {}

    public static GitLabProjectSecurityMetricsFilterBuilder builder() {
        return new GitLabProjectSecurityMetricsFilterBuilder();
    }

    public static GitLabProjectSecurityMetricsFilterBuilder builder(final GitLabProjectSecurityMetricsFilter from) {
        return new GitLabProjectSecurityMetricsFilterBuilder()
                .projectId(from.projectId())
                .reportType(from.reportType())
                .securityAttributesFilters(from.securityAttributesFilters())
                .trackedRefIds(from.trackedRefIds());
    }

    public GitLabProjectSecurityMetricsFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectSecurityMetricsFilterBuilder reportType(final List<GitLabVulnerabilityReportType> reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabProjectSecurityMetricsFilterBuilder securityAttributesFilters(final List<GitLabAttributeFilterInput> securityAttributesFilters) {
        this.securityAttributesFilters = securityAttributesFilters;
        return this;
    }

    public GitLabProjectSecurityMetricsFilterBuilder trackedRefIds(final List<String> trackedRefIds) {
        this.trackedRefIds = trackedRefIds;
        return this;
    }

    public GitLabProjectSecurityMetricsFilter build() {
        return new GitLabProjectSecurityMetricsFilter(projectId, reportType, securityAttributesFilters, trackedRefIds);
    }
}
