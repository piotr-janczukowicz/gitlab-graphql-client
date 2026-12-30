package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"acceptanceRate\":1.5" + "," + "\"authorsCount\":1" + ","
            + "\"codeReviewTime\":{\"max\": 1}" + "," + "\"dimensions\":{\"createdAt\": \"2024-05-01\"}" + ","
            + "\"mergedPerAuthorRatio\":1.5" + "," + "\"throughputCount\":1" + ","
            + "\"timeToFirstReview\":{\"max\": 1}" + "," + "\"timeToMerge\":{\"max\": 1}" + ","
            + "\"timeToMergeQuantile\":1.5" + "," + "\"totalCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.acceptanceRate());
        values.add(selector.authorsCount());
        values.add(selector.codeReviewTime(GitLabMergeRequestsAggregationResponseCodeReviewTimeMetricsSelector::max));
        values.add(selector.dimensions(GitLabMergeRequestsAggregationResponseDimensionsSelector::createdAt));
        values.add(selector.mergedPerAuthorRatio());
        values.add(selector.throughputCount());
        values.add(selector.timeToFirstReview(
                GitLabMergeRequestsAggregationResponseTimeToFirstReviewMetricsSelector::max));
        values.add(selector.timeToMerge(GitLabMergeRequestsAggregationResponseTimeToMergeMetricsSelector::max));
        values.add(selector.timeToMergeQuantile(
                GitLabMergeRequestsAggregationResponseTimeToMergeQuantileFilterBuilder.builder()
                        .quantile(1.5)
                        .build()));
        values.add(selector.totalCount());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabMergeRequestsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.timeToMergeQuantile());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestsAggregationResponseSelectorImpl::new,
                GitLabMergeRequestsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1, 1, LocalDate.of(2024, 5, 1), 1.5, 1, 1, 1, 1.5, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMergeRequestsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestsAggregationResponseSelectorImpl::new,
                GitLabMergeRequestsAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1.5);
    }
}
