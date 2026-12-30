package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupVulnerabilitiesFilterBuilder {

    private List<String> projectId;
    private List<GitLabVulnerabilityReportType> reportType;
    private List<GitLabVulnerabilitySeverity> severity;
    private List<GitLabVulnerabilityState> state;
    private List<GitLabVulnerabilityOwaspTop10> owaspTopTen;
    private List<GitLabVulnerabilityOwasp2021Top10> owaspTopTen2021;
    private List<GitLabVulnerabilityOwasp2025Top10> owaspTopTen2025;
    private String identifierName;
    private List<String> scanner;
    private List<String> scannerId;
    private GitLabVulnerabilitySort sort;
    private Boolean hasResolution;
    private Boolean hasAiResolution;
    private Boolean hasIssues;
    private Boolean hasMergeRequest;
    private List<String> image;
    private List<String> clusterId;
    private List<String> clusterAgentId;
    private List<GitLabVulnerabilityDismissalReason> dismissalReason;
    private Boolean hasRemediations;
    private GitLabReachabilityType reachability;
    private List<GitLabVulnerabilityFindingTokenStatusState> validityCheck;
    private List<GitLabPolicyViolations> policyViolations;
    private Boolean policyAutoDismissed;
    private Boolean falsePositive;
    private Boolean malware;
    private LocalDate dueDateAfter;
    private LocalDate dueDateBefore;
    private GitLabVulnerabilityDueDateWildcardId dueDateWildcard;
    private LocalDate detectedAfter;
    private LocalDate detectedBefore;
    private List<String> trackedRefIds;
    private GitLabSecurityTrackedRefScope trackedRefsScope;
    private List<GitLabAttributeFilterInput> securityAttributesFilters;
    private List<GitLabVulnerabilitySecurityBoundaryFilter> securityBoundary;
    private List<GitLabVulnerabilityAuthenticationFilter> authentication;
    private List<GitLabVulnerabilityAuthorizationFilter> authorization;
    private List<GitLabVulnerabilitySensitiveDataFilter> sensitiveData;

    private GitLabGroupVulnerabilitiesFilterBuilder() {}

    public static GitLabGroupVulnerabilitiesFilterBuilder builder() {
        return new GitLabGroupVulnerabilitiesFilterBuilder();
    }

    public static GitLabGroupVulnerabilitiesFilterBuilder builder(final GitLabGroupVulnerabilitiesFilter from) {
        return new GitLabGroupVulnerabilitiesFilterBuilder()
                .projectId(from.projectId())
                .reportType(from.reportType())
                .severity(from.severity())
                .state(from.state())
                .owaspTopTen(from.owaspTopTen())
                .owaspTopTen2021(from.owaspTopTen2021())
                .owaspTopTen2025(from.owaspTopTen2025())
                .identifierName(from.identifierName())
                .scanner(from.scanner())
                .scannerId(from.scannerId())
                .sort(from.sort())
                .hasResolution(from.hasResolution())
                .hasAiResolution(from.hasAiResolution())
                .hasIssues(from.hasIssues())
                .hasMergeRequest(from.hasMergeRequest())
                .image(from.image())
                .clusterId(from.clusterId())
                .clusterAgentId(from.clusterAgentId())
                .dismissalReason(from.dismissalReason())
                .hasRemediations(from.hasRemediations())
                .reachability(from.reachability())
                .validityCheck(from.validityCheck())
                .policyViolations(from.policyViolations())
                .policyAutoDismissed(from.policyAutoDismissed())
                .falsePositive(from.falsePositive())
                .malware(from.malware())
                .dueDateAfter(from.dueDateAfter())
                .dueDateBefore(from.dueDateBefore())
                .dueDateWildcard(from.dueDateWildcard())
                .detectedAfter(from.detectedAfter())
                .detectedBefore(from.detectedBefore())
                .trackedRefIds(from.trackedRefIds())
                .trackedRefsScope(from.trackedRefsScope())
                .securityAttributesFilters(from.securityAttributesFilters())
                .securityBoundary(from.securityBoundary())
                .authentication(from.authentication())
                .authorization(from.authorization())
                .sensitiveData(from.sensitiveData());
    }

    public GitLabGroupVulnerabilitiesFilterBuilder projectId(final List<String> projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder reportType(final List<GitLabVulnerabilityReportType> reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder severity(final List<GitLabVulnerabilitySeverity> severity) {
        this.severity = severity;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder state(final List<GitLabVulnerabilityState> state) {
        this.state = state;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder owaspTopTen(final List<GitLabVulnerabilityOwaspTop10> owaspTopTen) {
        this.owaspTopTen = owaspTopTen;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder owaspTopTen2021(final List<GitLabVulnerabilityOwasp2021Top10> owaspTopTen2021) {
        this.owaspTopTen2021 = owaspTopTen2021;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder owaspTopTen2025(final List<GitLabVulnerabilityOwasp2025Top10> owaspTopTen2025) {
        this.owaspTopTen2025 = owaspTopTen2025;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder identifierName(final String identifierName) {
        this.identifierName = identifierName;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder scanner(final List<String> scanner) {
        this.scanner = scanner;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder scannerId(final List<String> scannerId) {
        this.scannerId = scannerId;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder sort(final GitLabVulnerabilitySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder hasResolution(final Boolean hasResolution) {
        this.hasResolution = hasResolution;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder hasAiResolution(final Boolean hasAiResolution) {
        this.hasAiResolution = hasAiResolution;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder hasMergeRequest(final Boolean hasMergeRequest) {
        this.hasMergeRequest = hasMergeRequest;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder image(final List<String> image) {
        this.image = image;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder clusterId(final List<String> clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder clusterAgentId(final List<String> clusterAgentId) {
        this.clusterAgentId = clusterAgentId;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder dismissalReason(final List<GitLabVulnerabilityDismissalReason> dismissalReason) {
        this.dismissalReason = dismissalReason;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder hasRemediations(final Boolean hasRemediations) {
        this.hasRemediations = hasRemediations;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder reachability(final GitLabReachabilityType reachability) {
        this.reachability = reachability;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder validityCheck(final List<GitLabVulnerabilityFindingTokenStatusState> validityCheck) {
        this.validityCheck = validityCheck;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder policyViolations(final List<GitLabPolicyViolations> policyViolations) {
        this.policyViolations = policyViolations;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder policyAutoDismissed(final Boolean policyAutoDismissed) {
        this.policyAutoDismissed = policyAutoDismissed;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder falsePositive(final Boolean falsePositive) {
        this.falsePositive = falsePositive;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder malware(final Boolean malware) {
        this.malware = malware;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder dueDateAfter(final LocalDate dueDateAfter) {
        this.dueDateAfter = dueDateAfter;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder dueDateBefore(final LocalDate dueDateBefore) {
        this.dueDateBefore = dueDateBefore;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder dueDateWildcard(final GitLabVulnerabilityDueDateWildcardId dueDateWildcard) {
        this.dueDateWildcard = dueDateWildcard;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder detectedAfter(final LocalDate detectedAfter) {
        this.detectedAfter = detectedAfter;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder detectedBefore(final LocalDate detectedBefore) {
        this.detectedBefore = detectedBefore;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder trackedRefIds(final List<String> trackedRefIds) {
        this.trackedRefIds = trackedRefIds;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder trackedRefsScope(final GitLabSecurityTrackedRefScope trackedRefsScope) {
        this.trackedRefsScope = trackedRefsScope;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder securityAttributesFilters(final List<GitLabAttributeFilterInput> securityAttributesFilters) {
        this.securityAttributesFilters = securityAttributesFilters;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder securityBoundary(final List<GitLabVulnerabilitySecurityBoundaryFilter> securityBoundary) {
        this.securityBoundary = securityBoundary;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder authentication(final List<GitLabVulnerabilityAuthenticationFilter> authentication) {
        this.authentication = authentication;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder authorization(final List<GitLabVulnerabilityAuthorizationFilter> authorization) {
        this.authorization = authorization;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilterBuilder sensitiveData(final List<GitLabVulnerabilitySensitiveDataFilter> sensitiveData) {
        this.sensitiveData = sensitiveData;
        return this;
    }

    public GitLabGroupVulnerabilitiesFilter build() {
        return new GitLabGroupVulnerabilitiesFilter(projectId, reportType, severity, state, owaspTopTen, owaspTopTen2021, owaspTopTen2025, identifierName, scanner, scannerId, sort, hasResolution, hasAiResolution, hasIssues, hasMergeRequest, image, clusterId, clusterAgentId, dismissalReason, hasRemediations, reachability, validityCheck, policyViolations, policyAutoDismissed, falsePositive, malware, dueDateAfter, dueDateBefore, dueDateWildcard, detectedAfter, detectedBefore, trackedRefIds, trackedRefsScope, securityAttributesFilters, securityBoundary, authentication, authorization, sensitiveData);
    }
}
