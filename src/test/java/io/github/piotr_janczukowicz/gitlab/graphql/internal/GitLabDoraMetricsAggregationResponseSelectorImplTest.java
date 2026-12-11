package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDoraMetricsAggregationResponseSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"changeFailureRate\":1.5" + "," + "\"deploymentCountSum\":1" + "," + "\"deploymentFrequency\":1.5"
                    + "," + "\"dimensions\":{\"date\": \"2024-05-01\"}" + "," + "\"leadTimeForChangesQuantile\":1.5"
                    + "," + "\"timeToRestoreServiceQuantile\":1.5" + "," + "\"totalCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDoraMetricsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.changeFailureRate());
        values.add(selector.deploymentCountSum());
        values.add(selector.deploymentFrequency());
        values.add(selector.dimensions(GitLabDoraMetricsAggregationResponseDimensionsSelector::date));
        values.add(selector.leadTimeForChangesQuantile(
                GitLabDoraMetricsAggregationResponseLeadTimeForChangesQuantileFilterBuilder.builder()
                        .quantile(1.5)
                        .build()));
        values.add(selector.timeToRestoreServiceQuantile(
                GitLabDoraMetricsAggregationResponseTimeToRestoreServiceQuantileFilterBuilder.builder()
                        .quantile(1.5)
                        .build()));
        values.add(selector.totalCount());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDoraMetricsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.leadTimeForChangesQuantile());
        values.add(selector.timeToRestoreServiceQuantile());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDoraMetricsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDoraMetricsAggregationResponseSelectorImpl::new,
                GitLabDoraMetricsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1, 1.5, LocalDate.of(2024, 5, 1), 1.5, 1.5, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDoraMetricsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDoraMetricsAggregationResponseSelectorImpl::new,
                GitLabDoraMetricsAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5);
    }
}
