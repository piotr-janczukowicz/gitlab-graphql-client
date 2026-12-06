package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeBucketSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRiskScoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsMttrOverTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsRiskScoreFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesByAgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesByIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesOverTimeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesResolvedBySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityResolutionFunnelByReportTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"mttrOverTime\":[{\"count\": 1}]" + ","
            + "\"riskScore\":{\"projectCount\": 1}" + "," + "\"vulnerabilitiesByAge\":[{\"count\": 1}]" + ","
            + "\"vulnerabilitiesByIdentifier\":[{\"count\": 1}]" + ","
            + "\"vulnerabilitiesOverTime\":{\"nodes\": [{\"count\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"vulnerabilitiesPerSeverity\":{\"critical\": {\"count\": 1}}" + ","
            + "\"vulnerabilitiesResolvedBySource\":[{\"count\": 1}]" + ","
            + "\"vulnerabilityResolutionFunnel\":{\"byReportType\": [{\"reportType\": \"SAST\"}]}" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.mttrOverTime(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                GitLabSecurityMetricsMttrOverTimeFilterBuilder.builder()
                        .severity(List.of(GitLabVulnerabilitySeverity.INFO))
                        .build(),
                GitLabMttrOverTimeBucketSelector::count));
        values.add(selector.riskScore(
                GitLabSecurityMetricsRiskScoreFilterBuilder.builder()
                        .hasResolution(true)
                        .build(),
                GitLabRiskScoreSelector::projectCount));
        values.add(selector.vulnerabilitiesByAge(
                GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder.builder()
                        .severity(List.of(GitLabVulnerabilitySeverity.INFO))
                        .build(),
                GitLabVulnerabilitiesByAgeSelector::count));
        values.add(selector.vulnerabilitiesByIdentifier(
                GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder.builder()
                        .severity(List.of(GitLabVulnerabilitySeverity.INFO))
                        .build(),
                GitLabVulnerabilitiesByIdentifierSelector::count));
        values.add(selector.vulnerabilitiesOverTime(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                Paging.first(1),
                GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder.builder()
                        .severity(List.of(GitLabVulnerabilitySeverity.INFO))
                        .build(),
                GitLabVulnerabilitiesOverTimeSelector::count));
        values.add(selector.vulnerabilitiesPerSeverity(
                GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .build(),
                child -> child.critical(GitLabVulnerabilitySeverityCountSelector::count)));
        values.add(selector.vulnerabilitiesResolvedBySource(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                GitLabVulnerabilitiesResolvedBySourceSelector::count));
        values.add(selector.vulnerabilityResolutionFunnel(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                child -> child.byReportType(GitLabVulnerabilityResolutionFunnelByReportTypeSelector::reportType)));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabSecurityMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.mttrOverTime(
                LocalDate.of(2024, 5, 1), LocalDate.of(2024, 5, 1), GitLabMttrOverTimeBucketSelector::count));
        values.add(selector.riskScore(GitLabRiskScoreSelector::projectCount));
        values.add(selector.vulnerabilitiesByAge(GitLabVulnerabilitiesByAgeSelector::count));
        values.add(selector.vulnerabilitiesByIdentifier(GitLabVulnerabilitiesByIdentifierSelector::count));
        values.add(selector.vulnerabilitiesOverTime(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                Paging.first(1),
                GitLabVulnerabilitiesOverTimeSelector::count));
        values.add(selector.vulnerabilitiesPerSeverity(
                child -> child.critical(GitLabVulnerabilitySeverityCountSelector::count)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityMetricsSelectorImpl::new,
                GitLabSecurityMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(1),
                        1,
                        List.of(1),
                        List.of(1),
                        new Connection<>(List.of(1), false, null),
                        1,
                        List.of(1),
                        List.of(GitLabVulnerabilityReportType.SAST));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabSecurityMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityMetricsSelectorImpl::new,
                GitLabSecurityMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(List.of(1), 1, List.of(1), List.of(1), new Connection<>(List.of(1), false, null), 1);
    }
}
