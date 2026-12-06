package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationSecurityMetricsFilter(
        @Nullable List<String> projectId,
        @Nullable List<GitLabVulnerabilityReportType> reportType,
        @Experimental @Nullable List<GitLabAttributeFilterInput> securityAttributesFilters,
        @Experimental @Nullable List<String> trackedRefIds) {
    public GitLabOrganizationSecurityMetricsFilter {
        projectId = ListUtils.copy(projectId);
        reportType = ListUtils.copy(reportType);
        securityAttributesFilters = ListUtils.copy(securityAttributesFilters);
        trackedRefIds = ListUtils.copy(trackedRefIds);
    }
}
