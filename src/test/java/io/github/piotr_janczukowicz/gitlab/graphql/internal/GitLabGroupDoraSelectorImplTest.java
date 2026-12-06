package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkFiltersBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricBucketingInterval;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraMetricsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupDoraProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceProjectSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupDoraSelectorImplTest {

    private static final String RESPONSE = "{" + "\"metrics\":[{\"changeFailureRate\": 1.5}]" + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabGroupDoraSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metrics(
                GitLabGroupDoraMetricsFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .interval(GitLabDoraMetricBucketingInterval.ALL)
                        .environmentTiers(List.of(GitLabDeploymentTier.PRODUCTION))
                        .build(),
                GitLabDoraMetricSelector::changeFailureRate));
        values.add(selector.projects(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                Paging.first(1),
                GitLabGroupDoraProjectsFilterBuilder.builder()
                        .includeSubgroups(true)
                        .includeSiblingProjects(true)
                        .includeArchived(true)
                        .notAimedForDeletion(true)
                        .search("x")
                        .sort(GitLabNamespaceProjectSort.SIMILARITY)
                        .ids(List.of("x"))
                        .withIssuesEnabled(true)
                        .withMergeRequestsEnabled(true)
                        .withNamespaceDomainPages(true)
                        .archivedOnly(true)
                        .complianceFrameworkFilters(GitLabComplianceFrameworkFiltersBuilder.builder()
                                .build())
                        .hasCodeCoverage(true)
                        .hasVulnerabilities(true)
                        .sbomComponentId("x")
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabGroupDoraSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metrics(GitLabDoraMetricSelector::changeFailureRate));
        values.add(selector.projects(
                LocalDate.of(2024, 5, 1),
                LocalDate.of(2024, 5, 1),
                Paging.first(1),
                GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupDoraSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupDoraSelectorImpl::new, GitLabGroupDoraSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1.5), new Connection<>(List.of(1.5), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabGroupDoraSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupDoraSelectorImpl::new, GitLabGroupDoraSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(1.5), new Connection<>(List.of(1.5), false, null));
    }
}
