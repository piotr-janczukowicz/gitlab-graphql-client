package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"event\":\"x\"" + "," + "\"feature\":\"x\"" + ","
            + "\"flowType\":\"x\"" + "," + "\"group\":{\"achievementsPath\": \"x\"}" + ","
            + "\"timestamp\":\"2024-05-01\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.event());
        values.add(selector.feature());
        values.add(selector.flowType());
        values.add(selector.group(
                GitLabDuoUsageEventsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .depth(1)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.timestamp(GitLabDuoUsageEventsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.timestamp());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", LocalDate.of(2024, 5, 1), true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoUsageEventsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x", LocalDate.of(2024, 5, 1));
    }
}
