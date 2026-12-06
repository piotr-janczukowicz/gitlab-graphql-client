package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder;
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
class GitLabDuoToolCallsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"event\":\"x\"" + "," + "\"flowType\":\"x\"" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"timestamp\":\"2024-05-01\"" + ","
            + "\"toolAccess\":\"x\"" + "," + "\"toolName\":\"x\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.event());
        values.add(selector.flowType());
        values.add(selector.group(
                GitLabDuoToolCallsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .depth(1)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.timestamp(GitLabDuoToolCallsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        values.add(selector.toolAccess());
        values.add(selector.toolName());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.timestamp());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoToolCallsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", LocalDate.of(2024, 5, 1), "x", "x", true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoToolCallsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoToolCallsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x", LocalDate.of(2024, 5, 1));
    }
}
