package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterInput;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardClusterAgentsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardProjectsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardVulnerabilityGradesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardVulnerabilityGradesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolations;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReachabilityType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefScope;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthenticationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityAuthorizationFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDismissalReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityDueDateWildcardId;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityGrade;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwasp2021Top10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwasp2025Top10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityOwaspTop10;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityScannerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySecurityBoundaryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySensitiveDataFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeveritiesCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerableProjectsByGradeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabInstanceSecurityDashboardSelectorImpl implements GitLabInstanceSecurityDashboardSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String TYPE_DATE = "Date";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabInstanceSecurityDashboardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    @SuppressWarnings("deprecation")
    public <R extends @Nullable Object> Connection<R> clusterAgents(
            final Paging paging,
            final GitLabInstanceSecurityDashboardClusterAgentsFilter filter,
            final Function<GitLabClusterAgentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "clusterAgents",
                child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("hasVulnerabilities", TYPE_BOOLEAN, filter.hasVulnerabilities()),
                Argument.of("hasRemoteDevelopmentAgentConfig", TYPE_BOOLEAN, filter.hasRemoteDevelopmentAgentConfig()),
                Argument.of("hasWorkspacesAgentConfig", TYPE_BOOLEAN, filter.hasWorkspacesAgentConfig()),
                Argument.of("hasRemoteDevelopmentEnabled", TYPE_BOOLEAN, filter.hasRemoteDevelopmentEnabled()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> clusterAgents(
            final Paging paging, final Function<GitLabClusterAgentSelector, R> selection) {
        return clusterAgents(
                paging,
                GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitLabInstanceSecurityDashboardProjectsFilter filter,
            final Function<GitLabProjectSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitLabProjectSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("search", TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitLabProjectSelector, R> selection) {
        return projects(
                paging,
                GitLabInstanceSecurityDashboardProjectsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilityGrades(
            final GitLabInstanceSecurityDashboardVulnerabilityGradesFilter filter,
            final Function<GitLabVulnerableProjectsByGradeSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredList(
                "vulnerabilityGrades",
                child -> selection.apply(new GitLabVulnerableProjectsByGradeSelectorImpl(child)),
                Argument.of(
                        "letterGrade", "VulnerabilityGrade", filter.letterGrade(), GitLabVulnerabilityGrade::value));
    }

    @Override
    public <R extends @Nullable Object> List<R> vulnerabilityGrades(
            final Function<GitLabVulnerableProjectsByGradeSelector, R> selection) {
        return vulnerabilityGrades(
                GitLabInstanceSecurityDashboardVulnerabilityGradesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilityScanners(
            final Paging paging, final Function<GitLabVulnerabilityScannerSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "vulnerabilityScanners",
                child -> selection.apply(new GitLabVulnerabilityScannerSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            final GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilter filter,
            final Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "vulnerabilitySeveritiesCount",
                child -> selection.apply(new GitLabVulnerabilitySeveritiesCountSelectorImpl(child)),
                Argument.of("projectId", "[ID!]", filter.projectId()),
                Argument.of(
                        "reportType",
                        "[VulnerabilityReportType!]",
                        filter.reportType(),
                        GitLabVulnerabilityReportType::value),
                Argument.of(
                        "severity", "[VulnerabilitySeverity!]", filter.severity(), GitLabVulnerabilitySeverity::value),
                Argument.of("state", "[VulnerabilityState!]", filter.state(), GitLabVulnerabilityState::value),
                Argument.of(
                        "owaspTopTen",
                        "[VulnerabilityOwaspTop10!]",
                        filter.owaspTopTen(),
                        GitLabVulnerabilityOwaspTop10::value),
                Argument.of(
                        "owaspTopTen2021",
                        "[VulnerabilityOwasp2021Top10!]",
                        filter.owaspTopTen2021(),
                        GitLabVulnerabilityOwasp2021Top10::value),
                Argument.of(
                        "owaspTopTen2025",
                        "[VulnerabilityOwasp2025Top10!]",
                        filter.owaspTopTen2025(),
                        GitLabVulnerabilityOwasp2025Top10::value),
                Argument.of("scanner", "[String!]", filter.scanner()),
                Argument.of("scannerId", "[VulnerabilitiesScannerID!]", filter.scannerId()),
                Argument.of("hasIssues", TYPE_BOOLEAN, filter.hasIssues()),
                Argument.of("hasResolution", TYPE_BOOLEAN, filter.hasResolution()),
                Argument.of("hasAiResolution", TYPE_BOOLEAN, filter.hasAiResolution()),
                Argument.of("image", "[String!]", filter.image()),
                Argument.of("clusterAgentId", "[ClustersAgentID!]", filter.clusterAgentId()),
                Argument.of("hasMergeRequest", TYPE_BOOLEAN, filter.hasMergeRequest()),
                Argument.of(
                        "dismissalReason",
                        "[VulnerabilityDismissalReason!]",
                        filter.dismissalReason(),
                        GitLabVulnerabilityDismissalReason::value),
                Argument.of("hasRemediations", TYPE_BOOLEAN, filter.hasRemediations()),
                Argument.of("capped", TYPE_BOOLEAN, filter.capped()),
                Argument.of("identifierName", TYPE_STRING, filter.identifierName()),
                Argument.of("reachability", "ReachabilityType", filter.reachability(), GitLabReachabilityType::value),
                Argument.of(
                        "validityCheck",
                        "[VulnerabilityFindingTokenStatusState!]",
                        filter.validityCheck(),
                        GitLabVulnerabilityFindingTokenStatusState::value),
                Argument.of(
                        "policyViolations",
                        "[PolicyViolations!]",
                        filter.policyViolations(),
                        GitLabPolicyViolations::value),
                Argument.of("policyAutoDismissed", TYPE_BOOLEAN, filter.policyAutoDismissed()),
                Argument.of("falsePositive", TYPE_BOOLEAN, filter.falsePositive()),
                Argument.of("trackedRefIds", "[SecurityProjectTrackedContextID!]", filter.trackedRefIds()),
                Argument.of(
                        "trackedRefsScope",
                        "SecurityTrackedRefScope",
                        filter.trackedRefsScope(),
                        GitLabSecurityTrackedRefScope::value),
                Argument.of("malware", TYPE_BOOLEAN, filter.malware()),
                Argument.of("dueDateAfter", TYPE_DATE, filter.dueDateAfter()),
                Argument.of("dueDateBefore", TYPE_DATE, filter.dueDateBefore()),
                Argument.of(
                        "dueDateWildcard",
                        "VulnerabilityDueDateWildcardId",
                        filter.dueDateWildcard(),
                        GitLabVulnerabilityDueDateWildcardId::value),
                Argument.of("detectedAfter", TYPE_DATE, filter.detectedAfter()),
                Argument.of("detectedBefore", TYPE_DATE, filter.detectedBefore()),
                Argument.of(
                        "securityAttributesFilters",
                        "[AttributeFilterInput!]",
                        filter.securityAttributesFilters(),
                        GitLabAttributeFilterInput::toVariable),
                Argument.of(
                        "securityBoundary",
                        "[VulnerabilitySecurityBoundaryFilter!]",
                        filter.securityBoundary(),
                        GitLabVulnerabilitySecurityBoundaryFilter::value),
                Argument.of(
                        "authentication",
                        "[VulnerabilityAuthenticationFilter!]",
                        filter.authentication(),
                        GitLabVulnerabilityAuthenticationFilter::value),
                Argument.of(
                        "authorization",
                        "[VulnerabilityAuthorizationFilter!]",
                        filter.authorization(),
                        GitLabVulnerabilityAuthorizationFilter::value),
                Argument.of(
                        "sensitiveData",
                        "[VulnerabilitySensitiveDataFilter!]",
                        filter.sensitiveData(),
                        GitLabVulnerabilitySensitiveDataFilter::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R vulnerabilitySeveritiesCount(
            final Function<GitLabVulnerabilitySeveritiesCountSelector, R> selection) {
        return vulnerabilitySeveritiesCount(
                GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilterBuilder.builder()
                        .build(),
                selection);
    }
}
