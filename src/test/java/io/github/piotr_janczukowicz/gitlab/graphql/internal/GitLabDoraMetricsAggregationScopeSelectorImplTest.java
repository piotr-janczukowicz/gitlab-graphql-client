package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAggregationOrderBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationResponseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSortDirectionEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDoraMetricsAggregationScopeSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"aggregated\":{\"nodes\": [{\"changeFailureRate\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabDoraMetricsAggregationScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aggregated(
                Paging.first(1),
                GitLabDoraMetricsAggregationScopeAggregatedFilterBuilder.builder()
                        .orderBy(List.of(GitLabAggregationOrderBuilder.builder()
                                .direction(GitLabSortDirectionEnum.ASC)
                                .identifier("x")
                                .build()))
                        .build(),
                GitLabDoraMetricsAggregationResponseSelector::changeFailureRate));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDoraMetricsAggregationScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(
                selector.aggregated(Paging.first(1), GitLabDoraMetricsAggregationResponseSelector::changeFailureRate));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDoraMetricsAggregationScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDoraMetricsAggregationScopeSelectorImpl::new,
                GitLabDoraMetricsAggregationScopeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1.5), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDoraMetricsAggregationScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDoraMetricsAggregationScopeSelectorImpl::new,
                GitLabDoraMetricsAggregationScopeSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(1.5), false, null));
    }
}
