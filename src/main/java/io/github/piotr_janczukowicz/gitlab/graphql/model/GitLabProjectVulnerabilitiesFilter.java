package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectVulnerabilitiesFilter(
        @Nullable List<String> projectId,
        @Nullable List<GitLabVulnerabilityReportType> reportType,
        @Nullable List<GitLabVulnerabilitySeverity> severity,
        @Nullable List<GitLabVulnerabilityState> state,
        @Nullable List<GitLabVulnerabilityOwaspTop10> owaspTopTen,
        @Experimental @Nullable List<GitLabVulnerabilityOwasp2021Top10> owaspTopTen2021,
        @Experimental @Nullable List<GitLabVulnerabilityOwasp2025Top10> owaspTopTen2025,
        @Nullable String identifierName,
        @Nullable List<String> scanner,
        @Nullable List<String> scannerId,
        @Nullable GitLabVulnerabilitySort sort,
        @Nullable Boolean hasResolution,
        @Nullable Boolean hasAiResolution,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasMergeRequest,
        @Nullable List<String> image,
        @Nullable List<String> clusterId,
        @Nullable List<String> clusterAgentId,
        @Nullable List<GitLabVulnerabilityDismissalReason> dismissalReason,
        @Nullable Boolean hasRemediations,
        @Experimental @Nullable GitLabReachabilityType reachability,
        @Experimental @Nullable List<GitLabVulnerabilityFindingTokenStatusState> validityCheck,
        @Experimental @Nullable List<GitLabPolicyViolations> policyViolations,
        @Experimental @Nullable Boolean policyAutoDismissed,
        @Experimental @Nullable Boolean falsePositive,
        @Nullable Boolean malware,
        @Experimental @Nullable LocalDate dueDateAfter,
        @Experimental @Nullable LocalDate dueDateBefore,
        @Experimental @Nullable GitLabVulnerabilityDueDateWildcardId dueDateWildcard,
        @Experimental @Nullable LocalDate detectedAfter,
        @Experimental @Nullable LocalDate detectedBefore,
        @Experimental @Nullable List<String> trackedRefIds,
        @Experimental @Nullable GitLabSecurityTrackedRefScope trackedRefsScope,
        @Nullable List<GitLabAttributeFilterInput> securityAttributesFilters,
        @Experimental @Nullable List<GitLabVulnerabilitySecurityBoundaryFilter> securityBoundary,
        @Experimental @Nullable List<GitLabVulnerabilityAuthenticationFilter> authentication,
        @Experimental @Nullable List<GitLabVulnerabilityAuthorizationFilter> authorization,
        @Experimental @Nullable List<GitLabVulnerabilitySensitiveDataFilter> sensitiveData) {
    public GitLabProjectVulnerabilitiesFilter {
        projectId = ListUtils.copy(projectId);
        reportType = ListUtils.copy(reportType);
        severity = ListUtils.copy(severity);
        state = ListUtils.copy(state);
        owaspTopTen = ListUtils.copy(owaspTopTen);
        owaspTopTen2021 = ListUtils.copy(owaspTopTen2021);
        owaspTopTen2025 = ListUtils.copy(owaspTopTen2025);
        scanner = ListUtils.copy(scanner);
        scannerId = ListUtils.copy(scannerId);
        image = ListUtils.copy(image);
        clusterId = ListUtils.copy(clusterId);
        clusterAgentId = ListUtils.copy(clusterAgentId);
        dismissalReason = ListUtils.copy(dismissalReason);
        validityCheck = ListUtils.copy(validityCheck);
        policyViolations = ListUtils.copy(policyViolations);
        trackedRefIds = ListUtils.copy(trackedRefIds);
        securityAttributesFilters = ListUtils.copy(securityAttributesFilters);
        securityBoundary = ListUtils.copy(securityBoundary);
        authentication = ListUtils.copy(authentication);
        authorization = ListUtils.copy(authorization);
        sensitiveData = ListUtils.copy(sensitiveData);
    }
}
