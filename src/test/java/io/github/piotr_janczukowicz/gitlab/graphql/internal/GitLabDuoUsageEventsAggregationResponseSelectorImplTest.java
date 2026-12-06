package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoUsageEventsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dimensions\":{\"event\": \"x\"}" + "," + "\"featuresCount\":1" + ","
            + "\"previousPeriodUsersCount\":1" + "," + "\"returningUsersCount\":1" + "," + "\"totalCount\":1" + ","
            + "\"usersCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDuoUsageEventsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dimensions(GitLabDuoUsageEventsAggregationResponseDimensionsSelector::event));
        values.add(selector.featuresCount());
        values.add(selector.previousPeriodUsersCount());
        values.add(selector.returningUsersCount());
        values.add(selector.totalCount(GitLabDuoUsageEventsAggregationResponseTotalCountFilterBuilder.builder()
                .event(List.of("x"))
                .build()));
        values.add(selector.usersCount());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDuoUsageEventsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.totalCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoUsageEventsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoUsageEventsAggregationResponseSelectorImpl::new,
                GitLabDuoUsageEventsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, 1, 1, 1, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoUsageEventsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoUsageEventsAggregationResponseSelectorImpl::new,
                GitLabDuoUsageEventsAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1);
    }
}
