package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAttributeFilterOperator;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceSecurityDashboardVulnerabilityGradesFilterBuilder;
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
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabInstanceSecurityDashboardSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"clusterAgents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilityGrades\":[{\"count\": 1}]" + ","
            + "\"vulnerabilityScanners\":{\"nodes\": [{\"externalId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilitySeveritiesCount\":{\"critical\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabInstanceSecurityDashboardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clusterAgents(
                Paging.first(1),
                GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder.builder()
                        .hasVulnerabilities(true)
                        .hasRemoteDevelopmentAgentConfig(true)
                        .hasWorkspacesAgentConfig(true)
                        .hasRemoteDevelopmentEnabled(true)
                        .build(),
                GitLabClusterAgentSelector::createdAt));
        values.add(selector.projects(
                Paging.first(1),
                GitLabInstanceSecurityDashboardProjectsFilterBuilder.builder()
                        .search("x")
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.vulnerabilityGrades(
                GitLabInstanceSecurityDashboardVulnerabilityGradesFilterBuilder.builder()
                        .letterGrade(GitLabVulnerabilityGrade.A)
                        .build(),
                GitLabVulnerableProjectsByGradeSelector::count));
        values.add(selector.vulnerabilityScanners(Paging.first(1), GitLabVulnerabilityScannerSelector::externalId));
        values.add(selector.vulnerabilitySeveritiesCount(
                GitLabInstanceSecurityDashboardVulnerabilitySeveritiesCountFilterBuilder.builder()
                        .projectId(List.of("x"))
                        .reportType(List.of(GitLabVulnerabilityReportType.SAST))
                        .severity(List.of(GitLabVulnerabilitySeverity.INFO))
                        .state(List.of(GitLabVulnerabilityState.CONFIRMED))
                        .owaspTopTen(List.of(GitLabVulnerabilityOwaspTop10.A1_2017))
                        .owaspTopTen2021(List.of(GitLabVulnerabilityOwasp2021Top10.A1_2021))
                        .owaspTopTen2025(List.of(GitLabVulnerabilityOwasp2025Top10.A01_2025))
                        .scanner(List.of("x"))
                        .scannerId(List.of("x"))
                        .hasIssues(true)
                        .hasResolution(true)
                        .hasAiResolution(true)
                        .image(List.of("x"))
                        .clusterAgentId(List.of("x"))
                        .hasMergeRequest(true)
                        .dismissalReason(List.of(GitLabVulnerabilityDismissalReason.ACCEPTABLE_RISK))
                        .hasRemediations(true)
                        .capped(true)
                        .identifierName("x")
                        .reachability(GitLabReachabilityType.UNKNOWN)
                        .validityCheck(List.of(GitLabVulnerabilityFindingTokenStatusState.UNKNOWN))
                        .policyViolations(List.of(GitLabPolicyViolations.DISMISSED_IN_MR))
                        .policyAutoDismissed(true)
                        .falsePositive(true)
                        .trackedRefIds(List.of("x"))
                        .trackedRefsScope(GitLabSecurityTrackedRefScope.DEFAULT_BRANCHES)
                        .malware(true)
                        .dueDateAfter(LocalDate.of(2024, 5, 1))
                        .dueDateBefore(LocalDate.of(2024, 5, 1))
                        .dueDateWildcard(GitLabVulnerabilityDueDateWildcardId.NONE)
                        .detectedAfter(LocalDate.of(2024, 5, 1))
                        .detectedBefore(LocalDate.of(2024, 5, 1))
                        .securityAttributesFilters(List.of(GitLabAttributeFilterInputBuilder.builder()
                                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                                .attributes(List.of("x"))
                                .build()))
                        .securityBoundary(List.of(GitLabVulnerabilitySecurityBoundaryFilter.NETWORK_ACCESS))
                        .authentication(List.of(GitLabVulnerabilityAuthenticationFilter.REQUIRED))
                        .authorization(List.of(GitLabVulnerabilityAuthorizationFilter.ELEVATED))
                        .sensitiveData(List.of(GitLabVulnerabilitySensitiveDataFilter.SENSITIVE))
                        .build(),
                GitLabVulnerabilitySeveritiesCountSelector::critical));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabInstanceSecurityDashboardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clusterAgents(Paging.first(1), GitLabClusterAgentSelector::createdAt));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.vulnerabilityGrades(GitLabVulnerableProjectsByGradeSelector::count));
        values.add(selector.vulnerabilitySeveritiesCount(GitLabVulnerabilitySeveritiesCountSelector::critical));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabInstanceSecurityDashboardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabInstanceSecurityDashboardSelectorImpl::new,
                GitLabInstanceSecurityDashboardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        List.of(1),
                        new Connection<>(List.of("x"), false, null),
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabInstanceSecurityDashboardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabInstanceSecurityDashboardSelectorImpl::new,
                GitLabInstanceSecurityDashboardSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse("2024-05-01T10:15:30Z")), false, null),
                        new Connection<>(List.of(1.5), false, null),
                        List.of(1),
                        1);
    }
}
