package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"max\":1" + "," + "\"mean\":1.5" + "," + "\"min\":1" + ","
            + "\"quantile\":1.5" + "," + "\"sum\":1.5" + "}";

    private static List<Object> readWithArguments(
            final GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.max());
        values.add(selector.mean());
        values.add(selector.min());
        values.add(selector.quantile(
                GitLabMergeRequestsAggregationResponseTimeToMergeMetricsQuantileFilterBuilder.builder()
                        .quantile(1.5)
                        .build()));
        values.add(selector.sum());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.quantile());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImpl::new,
                GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1.5, 1, 1.5, 1.5);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImpl::new,
                GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1.5);
    }
}
