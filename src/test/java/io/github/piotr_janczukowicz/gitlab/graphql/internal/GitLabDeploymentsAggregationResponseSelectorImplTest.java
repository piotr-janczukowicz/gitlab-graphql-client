package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDurationMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeploymentsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"canceledRate\":1.5" + "," + "\"deploymentDurationQuantile\":1.5"
            + "," + "\"dimensions\":{\"createdAt\": \"2024-05-01\"}" + "," + "\"duration\":{\"max\": 1}" + ","
            + "\"failureRate\":1.5" + "," + "\"successRate\":1.5" + "," + "\"totalCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDeploymentsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canceledRate());
        values.add(selector.deploymentDurationQuantile(
                GitLabDeploymentsAggregationResponseDeploymentDurationQuantileFilterBuilder.builder()
                        .quantile(1.5)
                        .build()));
        values.add(selector.dimensions(GitLabDeploymentsAggregationResponseDimensionsSelector::createdAt));
        values.add(selector.duration(GitLabDeploymentsAggregationResponseDurationMetricsSelector::max));
        values.add(selector.failureRate());
        values.add(selector.successRate());
        values.add(selector.totalCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDeploymentsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deploymentDurationQuantile());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeploymentsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeploymentsAggregationResponseSelectorImpl::new,
                GitLabDeploymentsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, LocalDate.of(2024, 5, 1), 1, 1.5, 1.5, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDeploymentsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeploymentsAggregationResponseSelectorImpl::new,
                GitLabDeploymentsAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1.5);
    }
}
