package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"max\":1" + "," + "\"mean\":1.5" + "," + "\"min\":1" + ","
            + "\"quantile\":1.5" + "," + "\"sum\":1.5" + "}";

    private static List<Object> readWithArguments(
            final GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.max());
        values.add(selector.mean());
        values.add(selector.min());
        values.add(selector.quantile(
                GitLabAgentPlatformSessionsAggregationResponseDurationMetricsQuantileFilterBuilder.builder()
                        .quantile(1.5)
                        .build()));
        values.add(selector.sum());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.quantile());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImpl::new,
                        GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1.5, 1, 1.5, 1.5);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImpl::new,
                        GitLabAgentPlatformSessionsAggregationResponseDurationMetricsSelectorImplTest
                                ::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1.5);
    }
}
