package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"churnedUsersCount\":1" + "," + "\"closedMrCount\":{\"max\": 1}"
            + "," + "\"createdMrCount\":{\"max\": 1}" + "," + "\"creditsPerMergedMrRatio\":1.5" + ","
            + "\"creditsUsed\":{\"max\": 1.5}" + "," + "\"dimensions\":{\"createdAt\": \"2024-05-01\"}" + ","
            + "\"flowTypesCount\":1" + "," + "\"joinedUsersCount\":1" + "," + "\"mergedMrCount\":{\"max\": 1}" + ","
            + "\"openMrCount\":{\"max\": 1}" + "," + "\"previousPeriodUsersCount\":1" + "," + "\"projectsCount\":1"
            + "," + "\"returningUsersCount\":1" + "," + "\"totalCount\":1" + "," + "\"usersCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.churnedUsersCount());
        values.add(selector.closedMrCount(GitLabDuoWorkflowsAggregationResponseClosedMrCountMetricsSelector::max));
        values.add(selector.createdMrCount(GitLabDuoWorkflowsAggregationResponseCreatedMrCountMetricsSelector::max));
        values.add(selector.creditsPerMergedMrRatio());
        values.add(selector.creditsUsed(GitLabDuoWorkflowsAggregationResponseCreditsUsedMetricsSelector::max));
        values.add(selector.dimensions(GitLabDuoWorkflowsAggregationResponseDimensionsSelector::createdAt));
        values.add(selector.flowTypesCount());
        values.add(selector.joinedUsersCount());
        values.add(selector.mergedMrCount(GitLabDuoWorkflowsAggregationResponseMergedMrCountMetricsSelector::max));
        values.add(selector.openMrCount(GitLabDuoWorkflowsAggregationResponseOpenMrCountMetricsSelector::max));
        values.add(selector.previousPeriodUsersCount());
        values.add(selector.projectsCount());
        values.add(selector.returningUsersCount());
        values.add(selector.totalCount(GitLabDuoWorkflowsAggregationResponseTotalCountFilterBuilder.builder()
                .status(List.of("x"))
                .build()));
        values.add(selector.usersCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDuoWorkflowsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.totalCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowsAggregationResponseSelectorImpl::new,
                GitLabDuoWorkflowsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1.5, 1.5, LocalDate.of(2024, 5, 1), 1, 1, 1, 1, 1, 1, 1, 1, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowsAggregationResponseSelectorImpl::new,
                GitLabDuoWorkflowsAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1);
    }
}
