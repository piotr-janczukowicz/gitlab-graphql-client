package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationOrderBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSortDirectionEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoUsageEventsAggregationScopeSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"aggregated\":{\"nodes\": [{\"featuresCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabDuoUsageEventsAggregationScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aggregated(
                Paging.first(1),
                GitLabDuoUsageEventsAggregationScopeAggregatedFilterBuilder.builder()
                        .orderBy(List.of(GitLabAggregationOrderBuilder.builder()
                                .direction(GitLabSortDirectionEnum.ASC)
                                .identifier("x")
                                .build()))
                        .featuresCountFrom(1)
                        .featuresCountTo(1)
                        .build(),
                GitLabDuoUsageEventsAggregationResponseSelector::featuresCount));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDuoUsageEventsAggregationScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.aggregated(Paging.first(1), GitLabDuoUsageEventsAggregationResponseSelector::featuresCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoUsageEventsAggregationScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoUsageEventsAggregationScopeSelectorImpl::new,
                GitLabDuoUsageEventsAggregationScopeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoUsageEventsAggregationScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoUsageEventsAggregationScopeSelectorImpl::new,
                GitLabDuoUsageEventsAggregationScopeSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1), false, null));
    }
}
