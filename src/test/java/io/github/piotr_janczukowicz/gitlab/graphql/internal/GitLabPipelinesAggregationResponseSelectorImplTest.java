package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDurationMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseSourceRateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseTotalCountFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelinesAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dimensions\":{\"finishedAt\": \"2024-05-01\"}" + ","
            + "\"duration\":{\"max\": 1}" + "," + "\"durationQuantile\":1.5" + "," + "\"outcomeRate\":1.5" + ","
            + "\"sourceRate\":1.5" + "," + "\"totalCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabPipelinesAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dimensions(GitLabPipelinesAggregationResponseDimensionsSelector::finishedAt));
        values.add(selector.duration(GitLabPipelinesAggregationResponseDurationMetricsSelector::max));
        values.add(selector.durationQuantile(GitLabPipelinesAggregationResponseDurationQuantileFilterBuilder.builder()
                .quantile(1.5)
                .build()));
        values.add(selector.outcomeRate(GitLabPipelinesAggregationResponseOutcomeRateFilterBuilder.builder()
                .status(List.of("x"))
                .build()));
        values.add(selector.sourceRate(GitLabPipelinesAggregationResponseSourceRateFilterBuilder.builder()
                .source(List.of("x"))
                .build()));
        values.add(selector.totalCount(GitLabPipelinesAggregationResponseTotalCountFilterBuilder.builder()
                .source(List.of("x"))
                .status(List.of("x"))
                .build()));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabPipelinesAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.durationQuantile());
        values.add(selector.outcomeRate());
        values.add(selector.sourceRate());
        values.add(selector.totalCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelinesAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelinesAggregationResponseSelectorImpl::new,
                GitLabPipelinesAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), 1, 1.5, 1.5, 1.5, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabPipelinesAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelinesAggregationResponseSelectorImpl::new,
                GitLabPipelinesAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, 1.5, 1);
    }
}
