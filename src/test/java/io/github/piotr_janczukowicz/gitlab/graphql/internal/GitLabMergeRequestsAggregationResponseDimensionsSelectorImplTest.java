package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"author\":{\"active\": true}" + "," + "\"createdAt\":\"2024-05-01\""
            + "," + "\"createdByDuo\":true" + "," + "\"group\":{\"achievementsPath\": \"x\"}" + ","
            + "\"metricMergedAt\":\"2024-05-01\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"stateId\":\"x\"" + "," + "\"targetBranch\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt(GitLabMergeRequestsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        values.add(selector.createdByDuo());
        values.add(selector.group(
                GitLabMergeRequestsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .depth(1)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.metricMergedAt(
                GitLabMergeRequestsAggregationResponseDimensionsMetricMergedAtFilterBuilder.builder()
                        .granularity("x")
                        .origin(Instant.parse("2024-05-01T10:15:30Z"))
                        .build()));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.stateId());
        values.add(selector.targetBranch());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.metricMergedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl::new,
                GitLabMergeRequestsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, LocalDate.of(2024, 5, 1), true, "x", LocalDate.of(2024, 5, 1), 1.5, "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestsAggregationResponseDimensionsSelectorImpl::new,
                GitLabMergeRequestsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), "x", LocalDate.of(2024, 5, 1));
    }
}
