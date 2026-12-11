package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDoraMetricsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"date\":\"2024-05-01\"" + "," + "\"environment\":{\"autoDeleteAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"group\":{\"achievementsPath\": \"x\"}" + ","
                    + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(
            final GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.date(GitLabDoraMetricsAggregationResponseDimensionsDateFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        values.add(selector.environment(GitLabEnvironmentSelector::autoDeleteAt));
        values.add(selector.group(
                GitLabDoraMetricsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .depth(1)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.date());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDoraMetricsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), Instant.parse("2024-05-01T10:15:30Z"), "x", 1.5);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDoraMetricsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDoraMetricsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), "x");
    }
}
